package lommie.selkiechaos.items;

import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.skin.ModSkinTypes;
import net.fabricmc.fabric.impl.creativetab.FabricCreativeModeTabBuilderImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static Item register(String id, Function<Item.Properties, Item> factory, Item.Properties properties){
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SelkieChaos.id(id));
        return Registry.register(BuiltInRegistries.ITEM,key,factory.apply(properties.setId(key)));
    }

    public static final Item SEAL_SKIN = register("seal_skin",
            (p) -> new SkinItem(p, ModSkinTypes.SEAL), new Item.Properties());

    public static final Item CHEST = register("chest",
            (p) -> new BlockItem(ModBlocks.CHEST, p), new Item.Properties());


    public static final CreativeModeTab TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,SelkieChaos.id("tab"),
            new FabricCreativeModeTabBuilderImpl()
                    .title(Component.translatable("group.selkie-chaos.tab"))
                    .icon(() -> SEAL_SKIN.getDefaultInstance())
                    .displayItems((pram, out) -> {
                        out.accept(CHEST.getDefaultInstance());
                        out.accept(SEAL_SKIN.getDefaultInstance());
                    })
                    .build());


    public static void init(){}
}
