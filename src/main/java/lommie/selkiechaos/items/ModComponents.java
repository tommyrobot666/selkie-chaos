package lommie.selkiechaos.items;

import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModComponents {

    public static final DataComponentType<SkinData> SKIN_DATA = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE, SelkieChaos.id("skin_data"),
            DataComponentType.<SkinData>builder().persistent(SkinData.CODEC).networkSynchronized(SkinData.STREAM_CODEC).build());

    public static void init(){}
}
