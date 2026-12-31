package lommie.selkiechaos.blocks;

import lommie.selkiechaos.items.ModComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class SkinBlock extends BaseEntityBlock {
    // TODO ask how to render blockbench model in BlockEntityRenderer
    public static final IntegerProperty SKIN_TYPE_ID = IntegerProperty.create("skin",0,1);//99);

    public SkinBlock(Properties properties) {
        super(properties.instabreak().noOcclusion().noCollision());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new SkinBlockEntity(worldPosition, blockState);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SKIN_TYPE_ID);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(SKIN_TYPE_ID,context.getItemInHand().get(ModComponents.SKIN_DATA).skinType().getRawId());
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        ItemStack stack = ((SkinBlockEntity) params.getParameter(LootContextParams.BLOCK_ENTITY)).makeItem();
        return List.of(stack);
    }
}
