package lommie.selkiechaos.client.mixin;

import lommie.selkiechaos.client.render.SkinRenderLayer;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Method;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin {


    @Inject(method = "<init>", at = @At("TAIL"))
    void addRenderLayer(EntityRendererProvider.Context context, boolean slimSteve, CallbackInfo ci){
        try {
            Method addlayer = LivingEntityRenderer.class.getDeclaredMethod("addLayer", RenderLayer.class);
            addlayer.setAccessible(true);
            addlayer.invoke(this,new SkinRenderLayer<>(((AvatarRenderer) (Object) this), ArmorModelSet.bake(slimSteve ? ModelLayers.PLAYER_SLIM_ARMOR : ModelLayers.PLAYER_ARMOR, context.getModelSet(), (part) -> new PlayerModel(part, slimSteve)), context.getEquipmentRenderer()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    <AvatarlikeEntity extends Avatar & ClientAvatarEntity> void addSkinDataStuffff(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci){
        if (entity instanceof SkinContainer container){
            // yes, i am too lazy to create a getSkinData
            SkinData data = container.selkie_chaos$equipSkin(null);
            container.selkie_chaos$equipSkin(data);

            ((SkinContainer) state).selkie_chaos$equipSkin(data);
        }
    }
}
