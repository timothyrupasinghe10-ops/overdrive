package overdrive.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import overdrive.Overdrive;

@Mixin(LevelRenderer.class)
public class SkyMixin {
    @Inject(method = "addSkyPass", at = @At("HEAD"), cancellable = true)
    private void overdrive$skip(CallbackInfo ci) {
        if (Overdrive.maxFps) {
            ci.cancel();
        }
    }
}
