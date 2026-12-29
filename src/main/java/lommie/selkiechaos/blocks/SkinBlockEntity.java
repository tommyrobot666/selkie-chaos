package lommie.selkiechaos.blocks;

import lommie.selkiechaos.items.ModComponents;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class SkinBlockEntity extends BlockEntity {
    private SkinData data;

    public SkinBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlocks.SKIN_ENTITY, worldPosition, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.store("skin",SkinData.CODEC,data);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        data = input.read("skin",SkinData.CODEC).orElseThrow();
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        data = components.get(ModComponents.SKIN_DATA);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(ModComponents.SKIN_DATA,data);
    }

    public SkinData getSkinData(){
        return data;
    }
}
