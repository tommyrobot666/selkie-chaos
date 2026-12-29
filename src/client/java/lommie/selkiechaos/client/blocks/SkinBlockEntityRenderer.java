package lommie.selkiechaos.client.blocks;

import com.mojang.blaze3d.vertex.PoseStack;
import lommie.selkiechaos.blocks.SkinBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class SkinBlockEntityRenderer implements BlockEntityRenderer<SkinBlockEntity,SkinBlockEntityRenderState> {
    public SkinBlockEntityRenderer(BlockEntityRendererProvider.Context context){

    }

    @Override
    public SkinBlockEntityRenderState createRenderState() {
        return new SkinBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(SkinBlockEntity entity, SkinBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        state.setData(entity.getSkinData());
    }

    @Override
    public void submit(SkinBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.getData() == null){
            return;
        }

        // draw model
//        Minecraft.getInstance().getModelManager().getModel()
//        submitNodeCollector.submitModel();
    }
}
