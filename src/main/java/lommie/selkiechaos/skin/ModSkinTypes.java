package lommie.selkiechaos.skin;

import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.skin.types.SealSkin;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import java.util.function.Function;

public class ModSkinTypes {
    public static SkinType register(String id, Function<Identifier,SkinType> factory){
        Identifier iden = SelkieChaos.id(id);
        return Registry.register(SelkieChaos.SKIN_TYPES,iden,factory.apply(iden));
    }

    public static SkinType SEAL = register("seal", SealSkin::new);

    public static void init(){}
}
