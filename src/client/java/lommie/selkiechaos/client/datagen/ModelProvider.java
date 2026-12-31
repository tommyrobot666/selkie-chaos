package lommie.selkiechaos.client.datagen;

import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.blocks.SkinBlock;
import lommie.selkiechaos.items.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModelProvider extends FabricModelProvider {
    public ModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators g) {
        g.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.SKIN_BLOCK)
                        .with(PropertyDispatch.initial(SkinBlock.SKIN_TYPE_ID)
                                .select(0,BlockModelGenerators.plainVariant(
                                        SelkieChaos.id("skin/seal_skin")
                                ))
                                .select(1,BlockModelGenerators.plainVariant(
                                        SelkieChaos.id("skin/seal_skin")
                                ))
                        ).with(BlockModelGenerators.ROTATION_FACING)
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators g) {
        g.createFlatItemModel(ModItems.SEAL_SKIN, ModelTemplates.FLAT_ITEM);
    }
}
