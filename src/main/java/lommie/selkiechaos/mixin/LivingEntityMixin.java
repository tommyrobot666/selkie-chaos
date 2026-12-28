package lommie.selkiechaos.mixin;

import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.SkinContainer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "canBreatheUnderwater", at=@At("HEAD"), cancellable = true)
    public void breathUnderwater(CallbackInfoReturnable<Boolean> cir){
        if (this instanceof SkinContainer player && player.selkie_chaos$getPowers().contains(ModPowers.BREATH_UNDERWATER)) {
            cir.setReturnValue(true);
            cir.cancel();
        }
    }
}
