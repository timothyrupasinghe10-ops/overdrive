package overdrive;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;

public class Overdrive implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Overdrive loaded!");
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.screen == null && InputConstants.isKeyDown(client.getWindow(), InputConstants.KEY_O)) {
                client.setScreen(new Menu());
            }
        });
    }

    static void apply(int chunks, double entities, int blend, boolean fancy,
                      CloudStatus clouds, ParticleStatus particles) {
        Options o = Minecraft.getInstance().options;
        o.renderDistance().set(chunks);
        o.simulationDistance().set(Math.max(5, Math.min(chunks, 12)));
        o.entityDistanceScaling().set(entities);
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
            add(0, "Max Graphics", () -> apply(16, 1.0, 5, true, CloudStatus.FANCY, ParticleStatus.ALL));
            add(1, "High", () -> apply(12, 1.0, 3, true, CloudStatus.FANCY, ParticleStatus.ALL));
            add(2, "Medium", () -> apply(10, 1.0, 2, true, CloudStatus.FAST, ParticleStatus.DECREASED));
            add(3, "Performance", () -> apply(6, 0.75, 0, false, CloudStatus.OFF, ParticleStatus.DECREASED));
            add(4, "Max FPS", () -> apply(2, 0.5, 0, false, CloudStatus.OFF, ParticleStatus.MINIMAL));
        }

        private void add(int row, String name, Runnable action) {
            addRenderableWidget(Button.builder(Component.literal(name), b -> {
                action.run();
                onClose();
            }).bounds(width / 2 - 100, height / 2 - 60 + row * 24, 200, 20).build());
        }
    }
}
