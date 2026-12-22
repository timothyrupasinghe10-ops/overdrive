package overdrive.mixin;

import net.minecraft.client.renderer.texture.TextureAtlas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import overdrive.Overdrive;

@Mixin(TextureAtlas.class)
public class AnimationMixin {
    @Inject(method = "cycleAnimationFrames", at = @At("HEAD"), cancellable = true)
    private void overdrive$skip(CallbackInfo ci) {
        if (Overdrive.maxFps) {
            ci.cancel();
        }
    }
}
