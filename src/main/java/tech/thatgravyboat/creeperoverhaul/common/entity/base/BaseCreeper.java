package tech.thatgravyboat.creeperoverhaul.common.entity.base;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.phys.Vec3;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.object.PlayState;
import software.bernie.geckolib.animation.state.AnimationTest;
import software.bernie.geckolib.cache.GeckoLibResources;
import software.bernie.geckolib.loading.object.BakedAnimations;
import software.bernie.geckolib.util.GeckoLibUtil;
import tech.thatgravyboat.creeperoverhaul.api.PluginRegistry;
import tech.thatgravyboat.creeperoverhaul.common.entity.goals.CreeperAvoidEntitiesGoal;
import tech.thatgravyboat.creeperoverhaul.common.entity.goals.CreeperMeleeAttackGoal;
import tech.thatgravyboat.creeperoverhaul.common.entity.goals.CreeperSwellGoal;
import tech.thatgravyboat.creeperoverhaul.common.utils.AnimationConstants;
import tech.thatgravyboat.creeperoverhaul.common.utils.PlatformUtils;

import java.util.Collection;
import java.util.stream.Stream;

public class BaseCreeper extends Creeper implements GeoEntity, Shearable {

    private static final EntityDataAccessor<Boolean> DATA_IS_ATTACKING = SynchedEntityData.defineId(BaseCreeper.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IS_SHEARED = SynchedEntityData.defineId(BaseCreeper.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private int oldSwell;
    private int swell;
    private int maxSwell = 30;
    public final CreeperType type;

    public BaseCreeper(EntityType<? extends Creeper> entityType, Level level, CreeperType type) {
        super(entityType, level);
        this.type = type;
        if (!level.isClientSide()) {
            this.type.entities().forEach(e -> this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, e, true)));
        }
    }

    public static EntityType.EntityFactory<BaseCreeper> of(CreeperType type) {
        return (entityType, level) -> new BaseCreeper(entityType, level, type);
    }

    public static EntityType.EntityFactory<PassiveCreeper> ofPassive(CreeperType type) {
        return (entityType, level) -> new PassiveCreeper(entityType, level, type);
    }

    public static EntityType.EntityFactory<NeutralCreeper> ofNeutral(CreeperType type) {
        return (entityType, level) -> new NeutralCreeper(entityType, level, type);
    }

    //region Goals
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new CreeperSwellGoal(this));
        this.goalSelector.addGoal(3, new CreeperAvoidEntitiesGoal(this, 6.0F, 1.0, 1.2));
        registerMovementGoals();
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        registerAttackGoals();
        if (shouldRevenge()) this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
    }

    protected void registerAttackGoals() {
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true, (entity, level) ->
                PluginRegistry.getInstance().canAttack(this, entity)
        ));
        this.goalSelector.addGoal(4, new CreeperMeleeAttackGoal(this, 1.0, false));
    }

    protected void registerMovementGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
    }
    //endregion

    //region State Management
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_IS_ATTACKING, false);
        builder.define(DATA_IS_SHEARED, false);
    }

    public boolean isAttacking() {
        return this.getEntityData().get(DATA_IS_ATTACKING);
    }

    public void setAttacking(boolean attacking) {
        this.getEntityData().set(DATA_IS_ATTACKING, attacking);
    }

    public boolean isSheared() {
        return this.entityData.get(DATA_IS_SHEARED);
    }

    public void setSheared(boolean sheared) {
        this.getEntityData().set(DATA_IS_SHEARED, sheared);
    }
    //endregion

    //region NBT
    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Sheared", isSheared());
        tag.putShort("Fuse", (short)this.maxSwell);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput tag) {
        super.readAdditionalSaveData(tag);
        setSheared(tag.getBooleanOr("Sheared", false));
        this.maxSwell = tag.getShortOr("Fuse", (short) this.maxSwell);
    }
    //endregion

    //region Swelling
    @Override
    public boolean causeFallDamage(double f, float g, @NotNull DamageSource source) {
        boolean bl = super.causeFallDamage(f, g, source);
        this.swell += (int)(f * 1.5F);
        if (this.swell > this.maxSwell - 5) {
            this.swell = this.maxSwell - 5;
        }

        return bl;
    }

    public void tick() {
        if (this.isAlive()) {
            this.oldSwell = this.swell;
            if (this.isIgnited()) {
                this.setSwellDir(1);
            }

            int i = this.getSwellDir();
            if (i > 0 && this.swell == 0) {
                this.playSound(type.getPrimeSound(this).orElse(SoundEvents.CREEPER_PRIMED), 1.0F, 0.5F);
                this.gameEvent(GameEvent.PRIME_FUSE);
            }

            this.swell += i;
            if (this.swell < 0) {
                this.swell = 0;
            }

            if (this.swell >= this.maxSwell) {
                this.swell = this.maxSwell;
                explode();
            }
        }

        super.tick();
    }

    public void explode() {
        if (this.level() instanceof ServerLevel serverLevel) {
            Level.ExplosionInteraction interaction = PlatformUtils.getInteractionForCreeper(serverLevel);
            float radius = 3f * (this.isPowered() ? 2.0f : 1.0f);
            Vec3 center = this.position();
            this.dead = true;

            // Explosions no longer expose the blown blocks / hit players, so we
            // snapshot what we need around the creeper before exploding.
            List<BlockPos> candidates = this.type.replacer().isEmpty() ? List.of() : collectSolidBlocks(serverLevel, radius);
            List<Player> hitPlayers = this.type.inflictingPotions().isEmpty() ? List.of() : collectHitPlayers(serverLevel, center, radius);

            serverLevel.explode(this, center.x, center.y, center.z, radius, interaction);

            type.getExplosionSound(this).ifPresent(s -> serverLevel.playSound(null, this, s,
                    SoundSource.BLOCKS, 4.0F, (1.0F + (serverLevel.random.nextFloat() - serverLevel.random.nextFloat()) * 0.2F) * 0.7F));

            this.discard();
            hitPlayers.forEach(player -> this.type.inflictingPotions().stream().map(MobEffectInstance::new).forEach(player::addEffect));

            if (!candidates.isEmpty()) {
                final var entries = this.type.replacer().entrySet();
                candidates.stream()
                    .filter(pos -> serverLevel.getBlockState(pos).isAir())
                    .map(BlockPos::below)
                    .forEach(pos -> {
                        BlockState state = serverLevel.getBlockState(pos);
                        for (final var entry : entries) {
                            if (entry.getKey().test(state)) {
                                BlockState newState = entry.getValue().apply(this.random);
                                if (newState != null) {
                                    serverLevel.setBlock(pos, newState, Block.UPDATE_ALL);
                                    break;
                                }
                            }
                        }
                    });
            }

            var potions = Stream.concat(this.getActiveEffects().stream().map(MobEffectInstance::new), this.type.potionsWhenDead().stream().map(MobEffectInstance::new));
            summonCloudWithEffects(potions.toList());
        }
    }

    private List<BlockPos> collectSolidBlocks(ServerLevel level, float radius) {
        List<BlockPos> positions = new ArrayList<>();
        int r = Mth.ceil(radius);
        BlockPos origin = this.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-r, -r, -r), origin.offset(r, r, r))) {
            if (!level.getBlockState(pos).isAir()) {
                positions.add(pos.immutable());
            }
        }
        return positions;
    }

    private static List<Player> collectHitPlayers(ServerLevel level, Vec3 center, float radius) {
        double range = radius * 2.0;
        List<Player> players = new ArrayList<>();
        for (Player player : level.players()) {
            if (player.isSpectator() || (player.isCreative() && player.getAbilities().flying)) continue;
            if (player.distanceToSqr(center) > range * range) continue;
            if (ServerExplosion.getSeenPercent(center, player) <= 0) continue;
            players.add(player);
        }
        return players;
    }

    private void summonCloudWithEffects(Collection<MobEffectInstance> effects) {
        if (!effects.isEmpty()) {
            AreaEffectCloud cloud = new AreaEffectCloud(this.level(), this.getX(), this.getY(), this.getZ());
            cloud.setRadius(2.5F);
            cloud.setRadiusOnUse(-0.5F);
            cloud.setWaitTime(10);
            cloud.setDuration(cloud.getDuration() / 2);
            cloud.setRadiusPerTick(-cloud.getRadius() / cloud.getDuration());
            effects.forEach(cloud::addEffect);

            this.level().addFreshEntity(cloud);
        }
    }

    @Override
    public float getSwelling(float f) {
        return Mth.lerp(f, (float)this.oldSwell, (float)this.swell) / (this.maxSwell - 2f);
    }

    public boolean canSwell() {
        return isExplodingCreeper();
    }

    public boolean isExplodingCreeper() {
        return this.type.melee() == 0;
    }
    //endregion

    //region Interactions

    @Override
    protected @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        EquipmentSlot slot = hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
        if (isExplodingCreeper() && PlatformUtils.isFlintAndSteel(stack)) {
            this.level().playSound(player, this.blockPosition(), SoundEvents.FLINTANDSTEEL_USE, this.getSoundSource(), 1.0F, this.random.nextFloat() * 0.4F + 0.8F);
            if (!this.level().isClientSide()) {
                ignite();
                stack.hurtAndBreak(1, player, slot);
            }
            return InteractionResult.SUCCESS;
        }
        if (readyForShearing() && PlatformUtils.isShears(stack)) {
            if (this.level() instanceof ServerLevel serverLevel) {
                this.shear(serverLevel, SoundSource.PLAYERS, stack);
                this.gameEvent(GameEvent.SHEAR, player);
                stack.hurtAndBreak(1, player, slot);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
    //endregion

    //region Attacking
    public boolean shouldRevenge() {
        return true;
    }

    @Override
    public double getAttributeValue(Holder<Attribute> attribute) {
        return super.getAttributeValue(attribute) * (attribute.equals(Attributes.ATTACK_DAMAGE) && isPowered() ? 2 : 1);
    }

    @Override
    public boolean doHurtTarget(@NotNull ServerLevel serverLevel, @NotNull Entity entity) {
        if (canSwell()) return true;
        DamageSource damageSource = serverLevel.damageSources().mobAttack(this);
        float damage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        damage = EnchantmentHelper.modifyDamage(serverLevel, this.getWeaponItem(), entity, damageSource, damage);

        if (entity.hurtServer(serverLevel, damageSource, damage)) {
            float knockback = getKnockback(entity, damageSource);
            if (knockback > 0.0 && entity instanceof LivingEntity living) {
                living.knockback(knockback * 0.5F, Mth.sin(this.getYRot() * 0.017453292F), -Mth.cos(this.getYRot() * 0.017453292F));
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.6D, 1.0D, 0.6D));
            }

            EnchantmentHelper.doPostAttackEffects(serverLevel, entity, damageSource);
            this.setLastHurtMob(entity);
            return true;
        }

        return false;
    }

    @Override
    public float getSpeed() {
        return super.getSpeed() * (this.isPowered() ? 1.5F : 1.0F);
    }

    @Override
    public boolean isInvulnerableTo(@NotNull ServerLevel level, @NotNull DamageSource source) {
        return super.isInvulnerableTo(level, source) || type.immunities().contains(source);
    }

    @Override
    protected @NotNull AABB getAttackBoundingBox(double range) {
        AttributeInstance reachAttribute = this.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
        double reach = reachAttribute != null ? reachAttribute.getValue() : 0;
        return super.getAttackBoundingBox(range).inflate(reach, 0, reach);
    }

    //endregion

    //region Sounds

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return type.getHurtSound(this).orElseGet(() -> super.getHurtSound(source));
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return type.getDeathSound(this).orElseGet(super::getDeathSound);
    }

    @Override
    protected @NotNull SoundEvent getSwimSound() {
        return type.getSwimSound(this).orElseGet(super::getSwimSound);
    }

    //endregion

    //region Animation
    protected PlayState animate(AnimationTest<? extends BaseCreeper> test) {
        if (isAttacking() && hasAnimation(AnimationConstants.ATTACK_NAME)) {
            test.setAnimation(AnimationConstants.ATTACK);
        } else if (isPlayingAttack(test)) {
            return PlayState.CONTINUE;
        } else if (test.isMoving() && hasAnimation(AnimationConstants.WALK_NAME)) {
            test.setAnimation(AnimationConstants.WALK);
        } else if (hasAnimation(AnimationConstants.IDLE_NAME)) {
            test.setAnimation(AnimationConstants.IDLE);
        } else {
            return PlayState.STOP;
        }
        return PlayState.CONTINUE;
    }

    /**
     * GeckoLib 5 crashes the client when asked to play an animation the file does not contain
     * (GeckoLib 4 only logged it). Some creeper animation files lack e.g. the attack animation,
     * so check before playing. Only called client-side from the animation controller.
     */
    protected boolean hasAnimation(String name) {
        Identifier file = type.animation().apply(this);
        if (file == null) return false;
        BakedAnimations animations = GeckoLibResources.getBakedAnimations().cache().get(file);
        return animations != null && animations.animations().containsKey(name);
    }

    protected static boolean isPlayingAttack(AnimationTest<?> test) {
        return test.isCurrentAnimation(AnimationConstants.ATTACK) && !test.controller().hasAnimationFinished();
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<BaseCreeper>("controller", 3, this::animate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
    //endregion

    @Override
    public void shear(@NotNull ServerLevel level, @NotNull SoundSource soundSource, @NotNull ItemStack shears) {
        level.playSound(null, this, SoundEvents.SNOW_GOLEM_SHEAR, soundSource, 1.0F, 1.0F);
        this.setSheared(true);
        this.spawnAtLocation(level, this.type.shearDrop().get(), 1.7F);
    }

    @Override
    public boolean readyForShearing() {
        return !isSheared() && this.type.isShearable();
    }
}
