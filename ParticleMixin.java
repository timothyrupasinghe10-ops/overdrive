package overdrive.mixin;

import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import overdrive.Overdrive;

@Mixin(ParticleEngine.class)
public class ParticleMixin {
    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void overdrive$skip(CallbackInfo ci) {
        if (Overdrive.maxFps) {
            ci.cancel();
        }
    }
}
