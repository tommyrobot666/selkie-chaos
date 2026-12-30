package lommie.selkiechaos.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.Power;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(Player.class)
public class PlayerMixin implements SkinContainer {
    @Unique
    SkinData selkie_chaos$equippedSkin;
    @Unique
    List<Power> selkie_chaos$powers = List.of();

    @Unique
    @Override
    public SkinData selkie_chaos$equipSkin(SkinData newSkin){
        SkinData oldSkin = selkie_chaos$equippedSkin;
        selkie_chaos$equippedSkin = newSkin;
        if (newSkin == null) {
            selkie_chaos$powers = List.of();
        } else {
            selkie_chaos$powers = newSkin.getPowers();
        }
        return oldSkin;
    }

    @Unique
    @Override
    public List<Power> selkie_chaos$getPowers() {
        return selkie_chaos$powers;
    }

    @ModifyExpressionValue(method = "getDestroySpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;getValue()D", ordinal = 0))
    double underwaterMiner(double original){
        if (this.selkie_chaos$getPowers().contains(ModPowers.UNDERWATER_MINING)){
            return 2;
        }
        return original;
    }

    @ModifyExpressionValue(method = "getDestroySpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;onGround()Z", ordinal = 0))
    boolean underwaterMiner2(boolean original){
        if (this.selkie_chaos$getPowers().contains(ModPowers.UNDERWATER_MINING)){
            return true;
        }
        return original;
    }
}
