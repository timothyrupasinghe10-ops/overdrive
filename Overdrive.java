package overdrive;

import com.mojang.blaze3d.platform.InputConstants;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;

public class Overdrive implements ClientModInitializer {
    public static boolean maxFps;
    private static final Path FLAG = FabricLoader.getInstance().getConfigDir().resolve("overdrive-maxfps");

    @Override
    public void onInitializeClient() {
        maxFps = Files.exists(FLAG);
        System.out.println("Overdrive loaded!");
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.screen == null && InputConstants.isKeyDown(client.getWindow(), InputConstants.KEY_O)) {
                client.setScreen(new Menu());
            }
        });
    }

    static void setMaxFps(boolean on) {
        maxFps = on;
        try {
            if (on) {
                Files.writeString(FLAG, "on");
            } else {
                Files.deleteIfExists(FLAG);
            }
        } catch (IOException e) {
            System.out.println("Overdrive could not save its setting: " + e);
        }
    }

    // Simulation distance is left alone, so farms and mobs behave as before.
    static void apply(int chunks, int blend, boolean fancy, CloudStatus clouds,
                      ParticleStatus particles, boolean max) {
        Options o = Minecraft.getInstance().options;
        setMaxFps(max);
        o.renderDistance().set(chunks);
        o.entityDistanceScaling().set(1.0);
        o.biomeBlendRadius().set(blend);
        o.entityShadows().set(fancy);
        o.ambientOcclusion().set(fancy);
        o.cloudStatus().set(clouds);
        o.particles().set(particles);
        o.enableVsync().set(false);
        o.framerateLimit().set(260);
        o.save();
    }

    static class Menu extends Screen {
        Menu() {
            super(Component.literal("Overdrive"));
        }

        @Override
        protected void init() {
            add(0, "Max Graphics", () -> apply(16, 5, true, CloudStatus.FANCY, ParticleStatus.ALL, false));
            add(1, "High", () -> apply(12, 3, true, CloudStatus.FANCY, ParticleStatus.ALL, false));
            add(2, "Medium", () -> apply(10, 2, true, CloudStatus.FAST, ParticleStatus.DECREASED, false));
            add(3, "Performance", () -> apply(6, 0, false, CloudStatus.OFF, ParticleStatus.DECREASED, false));
            add(4, "Max FPS", () -> apply(4, 0, false, CloudStatus.OFF, ParticleStatus.MINIMAL, true));
        }

        private void add(int row, String name, Runnable action) {
            addRenderableWidget(Button.builder(Component.literal(name), b -> {
                action.run();
                onClose();
            }).bounds(width / 2 - 100, height / 2 - 60 + row * 24, 200, 20).build());
        }
    }
}
