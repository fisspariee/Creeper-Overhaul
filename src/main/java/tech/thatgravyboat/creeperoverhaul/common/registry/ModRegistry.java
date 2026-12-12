package tech.thatgravyboat.creeperoverhaul.common.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import tech.thatgravyboat.creeperoverhaul.Creepers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Minimal replacement for ResourcefulLib's registries: entries are queued and
 * registered into the vanilla registry when {@link #init()} is called.
 */
public final class ModRegistry<T> {

    private final Registry<T> registry;
    private final List<Entry<? extends T>> entries = new ArrayList<>();
    private boolean initialized;

    private ModRegistry(Registry<T> registry) {
        this.registry = registry;
    }

    public static <T> ModRegistry<T> create(Registry<T> registry) {
        return new ModRegistry<>(registry);
    }

    public <V extends T> Entry<V> register(String name, Function<ResourceKey<T>, V> factory) {
        if (initialized) throw new IllegalStateException("Registry already initialized");
        Entry<V> entry = new Entry<>(ResourceKey.create(registry.key(), Creepers.id(name)), factory);
        entries.add(entry);
        return entry;
    }

    public <V extends T> Entry<V> register(String name, Supplier<V> factory) {
        return register(name, key -> factory.get());
    }

    public List<Entry<? extends T>> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public void init() {
        if (initialized) return;
        initialized = true;
        for (Entry<? extends T> entry : entries) {
            entry.register(registry);
        }
    }

    public static final class Entry<V> implements Supplier<V> {
        private final ResourceKey<?> key;
        private final Function<?, V> factory;
        private V value;

        private Entry(ResourceKey<?> key, Function<?, V> factory) {
            this.key = key;
            this.factory = factory;
        }

        @SuppressWarnings({"unchecked", "rawtypes"})
        private void register(Registry registry) {
            V created = (V) ((Function) factory).apply(key);
            this.value = (V) Registry.register(registry, (ResourceKey) key, created);
        }

        @Override
        public V get() {
            return Objects.requireNonNull(value, () -> "Registry entry " + key.identifier() + " is not registered yet");
        }
    }
}
