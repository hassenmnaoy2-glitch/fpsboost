package com.fpsboost;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.particle.ParticlesMode;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FpsBoostClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(FpsBoostClient::applyOnce);
    }

    // Runs only on the first launch so it never overrides your later changes.
    // Delete config/fpsboost.applied to apply again.
    private static void applyOnce(MinecraftClient client) {
        Path marker = FabricLoader.getInstance().getConfigDir().resolve("fpsboost.applied");
        if (Files.exists(marker)) return;

        GameOptions o = client.options;

        // Fast preset first, then individual overrides on top of it.
        o.applyGraphicsMode(GraphicsMode.FAST);

        o.getViewDistance().setValue(10);
        o.getSimulationDistance().setValue(6);
        o.getParticles().setValue(ParticlesMode.MINIMAL);
        o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
        o.getEntityDistanceScaling().setValue(0.75);
        o.getBiomeBlendRadius().setValue(0);
        o.getEntityShadows().setValue(false);
        o.getBobView().setValue(false);
        o.getEnableVsync().setValue(false);
        o.getMaxFps().setValue(260);
        o.write();

        try {
            Files.writeString(marker, "Delete this file to re-apply FPS Boost settings.");
        } catch (IOException ignored) {
        }
    }
}
