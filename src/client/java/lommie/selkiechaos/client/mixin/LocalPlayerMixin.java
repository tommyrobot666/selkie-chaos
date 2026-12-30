package lommie.selkiechaos.client.mixin;

import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.SkinContainer;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    @Inject(method = "getWaterVision", at = @At("HEAD"), cancellable = true)
    void seeUnderwater(CallbackInfoReturnable<Float> cir){
        if (((SkinContainer) this).selkie_chaos$getPowers().contains(ModPowers.UNDERWATER_VISION)){
            cir.setReturnValue(10f);
            cir.cancel();
        }
    }
}
