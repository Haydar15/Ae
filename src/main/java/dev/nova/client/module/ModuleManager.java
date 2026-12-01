package dev.nova.client.module;

import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) {
        modules.add(module);
    }

    public void registerDefaults() {
        register(new Module("Example Toggle", "A safe example module to test the module lifecycle.", Category.MISC) {});
        register(new Module("Sprint Helper", "Reserved for a configurable movement helper.", Category.MOVEMENT) {});
        register(new Module("Visual HUD", "Reserved for client-side HUD elements.", Category.RENDER) {});
    }

    public void tick(MinecraftClient client) {
        for (Module module : modules) {
            if (module.isEnabled()) module.onTick(client);
        }
    }

    public List<Module> all() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> byCategory(Category category) {
        return modules.stream().filter(m -> m.category() == category).toList();
    }
}
