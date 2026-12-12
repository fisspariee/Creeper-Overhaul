package tech.thatgravyboat.creeperoverhaul.common.registry;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.function.Supplier;

public class ModCreativeTabs {

    public static final ModRegistry<CreativeModeTab> CREATIVE_TABS = ModRegistry.create(BuiltInRegistries.CREATIVE_MODE_TAB);

    public static final Supplier<CreativeModeTab> CREEPER_OVERHAUL = CREATIVE_TABS.register("item_group", () ->
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.creeperoverhaul.item_group"))
                    .icon(() -> new ItemStack(Items.CREEPER_HEAD))
                    .displayItems((params, output) -> ModItems.ITEMS.getEntries().forEach(entry -> output.accept(entry.get())))
                    .build());
}
