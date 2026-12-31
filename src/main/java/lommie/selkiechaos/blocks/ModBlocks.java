package lommie.selkiechaos.blocks;

import lommie.selkiechaos.SelkieChaos;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static Block register(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties){
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, SelkieChaos.id(id));
        return Registry.register(BuiltInRegistries.BLOCK,key,factory.apply(properties.setId(key)));
    }

    public static <T extends BlockEntity> BlockEntityType<T> register(
            String id,
            FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory,
            Block... blocks
    ) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, SelkieChaos.id(id), FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    public static final Block SKIN_BLOCK = register("skin",SkinBlock::new,
            BlockBehaviour.Properties.of().sound(BlockSoundSets.MOSS_CARPET));
    public static final BlockEntityType<SkinBlockEntity> SKIN_ENTITY = register("skin",SkinBlockEntity::new,SKIN_BLOCK);

    public static final Block CHEST = register("chest",ChestBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CHEST));
    public static final BlockEntityType<ChestBlockEntity> CHEST_ENTITY = register("chest",ChestBlockEntity::new,CHEST);

    public static void init(){}
}
