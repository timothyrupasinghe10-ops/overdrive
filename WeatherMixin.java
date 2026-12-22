package overdrive.mixin;

import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import overdrive.Overdrive;

@Mixin(WeatherEffectRenderer.class)
public class WeatherMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void overdrive$skip(CallbackInfo ci) {
        if (Overdrive.maxFps) {
            ci.cancel();
        }
    }
}
