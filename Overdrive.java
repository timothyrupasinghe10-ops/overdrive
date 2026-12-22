package overdrive;

import net.fabricmc.api.ClientModInitializer;

public class Overdrive implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Overdrive loaded!");
    }
}
