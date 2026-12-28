package lommie.selkiechaos.items;

import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.skin.ModSkinTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static Item register(String id, Function<Item.Properties, Item> factory, Item.Properties properties){
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SelkieChaos.id(id));
        return Registry.register(BuiltInRegistries.ITEM,key,factory.apply(properties.setId(key)));
    }

    public static final Item SEAL_SKIN = register("seal_skin",
            (p) -> new SkinItem(p, ModSkinTypes.SEAL), new Item.Properties());

    public static void init(){}
}
