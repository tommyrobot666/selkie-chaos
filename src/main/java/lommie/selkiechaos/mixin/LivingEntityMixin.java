package lommie.selkiechaos.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.SkinContainer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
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

    @Inject(method = "travelInWater", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getAttributeValue(Lnet/minecraft/core/Holder;)D", ordinal = 0, shift = At.Shift.BEFORE))
    void swimmFaster(Vec3 input, double baseGravity, boolean isFalling, double oldY, CallbackInfo ci, @Local(name = "slowDown", ordinal = 0) double slowDown){
        if (this instanceof SkinContainer player && player.selkie_chaos$getPowers().contains(ModPowers.MORE_SWIM_SPEED)) {
            slowDown = 177f;
        }
    }
}
