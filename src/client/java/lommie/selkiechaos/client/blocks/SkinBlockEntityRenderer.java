package lommie.selkiechaos.client.blocks;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import lommie.selkiechaos.blocks.SkinBlockEntity;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class SkinBlockEntityRenderer implements BlockEntityRenderer<SkinBlockEntity,SkinBlockEntityRenderState> {
    private final Font font;

    public SkinBlockEntityRenderer(BlockEntityRendererProvider.Context context){
        this.font = context.font();
    }

    @Override
    public SkinBlockEntityRenderState createRenderState() {
        return new SkinBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(SkinBlockEntity entity, SkinBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        state.setData(entity.getSkinData());
        state.setPlayerName(entity.getPlayerName());
    }

    @Override
    public void submit(SkinBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.getData() == null){
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0,.3,0);
        poseStack.scale(1/18f, 1/18f, 1/18f);
        BlockPos camDiff = camera.blockPos.subtract(state.blockPos);
        poseStack.rotate(Axis.YP,((float) Math.atan2(camDiff.getX(), camDiff.getZ())));

        float nameTextWidth = this.font.width(state.getPlayerName());
        submitNodeCollector.submitText(poseStack,nameTextWidth/2,-4,state.getPlayerName().getVisualOrderText(),true, Font.DisplayMode.SEE_THROUGH,state.lightCoords,0xffffffff,0xaaaaaabb,0xffffffff);

        poseStack.popPose();

        // draw model
//        Minecraft.getInstance().getModelManager().getModel()
//        submitNodeCollector.submitModel();
    }

//    @Override
//    public boolean shouldRender(SkinBlockEntity blockEntity, Vec3 cameraPosition) {
//        return true;
//    }
}
