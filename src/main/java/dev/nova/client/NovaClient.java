package dev.nova.client;

import dev.nova.client.gui.ClickGuiScreen;
import dev.nova.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public final class NovaClient implements ClientModInitializer {
    public static final String NAME = "NovaClient";
    public static final ModuleManager MODULES = new ModuleManager();
    private boolean menuKeyWasDown;

    @Override
    public void onInitializeClient() {
        MODULES.registerDefaults();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            MODULES.tick(client);

            long window = client.getWindow().getHandle();
            boolean down = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (down && !menuKeyWasDown && client.currentScreen == null) {
                client.setScreen(new ClickGuiScreen());
            }
            menuKeyWasDown = down;
        });
    }
}
