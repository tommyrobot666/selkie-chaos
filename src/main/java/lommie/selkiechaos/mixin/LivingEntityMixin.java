package lommie.selkiechaos.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.SkinContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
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

    @ModifyExpressionValue(method = "travelInWater", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;multiply(DDD)Lnet/minecraft/world/phys/Vec3;", ordinal = 0))
    Vec3 swimmFaster(Vec3 original){
        if (this instanceof SkinContainer player && player.selkie_chaos$getPowers().contains(ModPowers.MORE_SWIM_SPEED)) {
            return original.multiply(1.09,1.07,1.09);
        }
        return original;
    }
}
