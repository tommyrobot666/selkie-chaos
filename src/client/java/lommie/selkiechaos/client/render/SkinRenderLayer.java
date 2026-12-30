package lommie.selkiechaos.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import lommie.selkiechaos.client.mixin.AvatarRendererMixin;
import lommie.selkiechaos.skin.SkinContainer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class SkinRenderLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> extends RenderLayer<S, M> {
    private final ArmorModelSet<A> modelSet;
    private final ArmorModelSet<A> babyModelSet;
    private final EquipmentLayerRenderer equipmentRenderer;

    public SkinRenderLayer(final RenderLayerParent<S, M> renderer, final ArmorModelSet<A> modelSet, final EquipmentLayerRenderer equipmentRenderer) {
        this(renderer, modelSet, modelSet, equipmentRenderer);
    }

    public SkinRenderLayer(final RenderLayerParent<S, M> renderer, final ArmorModelSet<A> modelSet, final ArmorModelSet<A> babyModelSet, final EquipmentLayerRenderer equipmentRenderer) {
        super(renderer);
        this.modelSet = modelSet;
        this.babyModelSet = babyModelSet;
        this.equipmentRenderer = equipmentRenderer;
    }

    private static boolean shouldRender(SkinContainer container) {
        return container.selkie_chaos$equipSkin(null) != null;
    }

    public void submit(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final int lightCoords, final S state, final float yRot, final float xRot) {
        this.renderArmorPiece(poseStack, submitNodeCollector, EquipmentSlot.CHEST, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, EquipmentSlot.LEGS, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, EquipmentSlot.FEET, lightCoords, state);
        this.renderArmorPiece(poseStack, submitNodeCollector, EquipmentSlot.HEAD, lightCoords, state);
    }

    private void renderArmorPiece(final PoseStack poseStack, final SubmitNodeCollector submitNodeCollector, final EquipmentSlot slot, final int lightCoords, final S state) {
        if (shouldRender((SkinContainer) state)) {
            A model = this.getArmorModel(state, slot);
            EquipmentClientInfo.LayerType layerType = state.isBaby && state.entityType != EntityTypes.ARMOR_STAND ? EquipmentClientInfo.LayerType.HUMANOID_BABY : (this.usesInnerModel(slot) ? EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS : EquipmentClientInfo.LayerType.HUMANOID);
            this.equipmentRenderer.renderLayers(layerType,
                    ResourceKey.create(EquipmentAssets.ROOT_ID,
                    ((SkinContainer) state).selkie_chaos$equipSkin(null).skinType().getId().withSuffix("_skin").withPrefix(((SkinContainer) state).selkie_chaos$equipSkin(null).getSkinLooksVariant())),
                    model, state, ItemStack.EMPTY, poseStack, submitNodeCollector, lightCoords, state.outlineColor);
        }
    }

    private A getArmorModel(final S state, final EquipmentSlot slot) {
        return (A)((state.isBaby ? this.babyModelSet : this.modelSet).get(slot));
    }

    private boolean usesInnerModel(final EquipmentSlot slot) {
        return slot == EquipmentSlot.LEGS;
    }
}
