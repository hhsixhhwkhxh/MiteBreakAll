package hhsixhhwkhxh.mite.entity.model;

import hhsixhhwkhxh.mite.MiteBreakAll;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final ModelLayerLocation BROWN_BEAR = register("brown_bear");
    public static final ModelLayerLocation BROWN_BEAR_BABY = register("brown_bear_baby");

    public static final ModelLayerLocation ELEPHANT = register("elephant");
    public static final ModelLayerLocation ELEPHANT_BABY = register("elephant_baby");

    public static final ModelLayerLocation COUGAR = register("cougar");
    public static final ModelLayerLocation COUGAR_BABY = register("cougar_baby");

    public static final ModelLayerLocation MALLARD = register("mallard");

    public static final ModelLayerLocation SHARK = register("shark");

    public static final ModelLayerLocation COYOTE = register("coyote");
    public static final ModelLayerLocation COYOTE_BABY = register("coyote_baby");

    private static ModelLayerLocation register(String path){
        return new ModelLayerLocation(
                ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, path),
                "main"
        );
    }
}
