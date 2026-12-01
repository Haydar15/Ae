package dev.nova.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class NovaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("NovaClient initialized!");
    }
}
