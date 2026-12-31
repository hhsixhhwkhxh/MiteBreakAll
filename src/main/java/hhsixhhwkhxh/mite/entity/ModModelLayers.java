package hhsixhhwkhxh.mite.entity;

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


    public static final ModelLayerLocation BIOME_ZOMBIE = register("biome_zombie");
    public static final ModelLayerLocation BIOME_ZOMBIE_BABY = register("biome_zombie_baby");
    public static final ModelLayerLocation BIOME_ZOMBIE_BABY_INNER_ARMOR = registerInnerArmor("biome_zombie_baby");
    public static final ModelLayerLocation BIOME_ZOMBIE_BABY_OUTER_ARMOR = registerOuterArmor("biome_zombie_baby");
    public static final ModelLayerLocation BIOME_ZOMBIE_INNER_ARMOR = registerInnerArmor("biome_zombie");
    public static final ModelLayerLocation BIOME_ZOMBIE_OUTER_ARMOR = registerOuterArmor("biome_zombie");

    public static final ModelLayerLocation CONFUSED_CREEPER = register("confused_creeper");

    public static final ModelLayerLocation SPLITTING_CREEPER = register("splitting_creeper");

    public static final ModelLayerLocation SMALL_CREEPER = register("small_creeper");

    public static final ModelLayerLocation SNOW_CREEPER = register("snow_creeper");

    public static final ModelLayerLocation BIOME_SPIDER = register("biome_spider");

    public static final ModelLayerLocation WOOD_SPIDER = register("wood_spider");
    public static final ModelLayerLocation BLACK_WIDOW_SPIDER = register("black_widow_spider");
    public static final ModelLayerLocation DEMON_SPIDER = register("demon_spider");
    public static final ModelLayerLocation PHASE_SPIDER = register("phase_spider");

    public static final ModelLayerLocation MITE_SKELETON = register("mite_skeleton");
    public static final ModelLayerLocation MITE_SKELETON_INNER_ARMOR = registerInnerArmor("mite_skeleton");
    public static final ModelLayerLocation MITE_SKELETON_OUTER_ARMOR = registerOuterArmor("mite_skeleton");

    private static ModelLayerLocation registerInnerArmor(String path) {
        return register(path, "inner_armor");
    }

    private static ModelLayerLocation registerOuterArmor(String path) {
        return register(path, "outer_armor");
    }

    private static ModelLayerLocation register(String path, String model) {
        return new ModelLayerLocation(
                ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, path),
                model
        );
    }

    private static ModelLayerLocation register(String path){
        return new ModelLayerLocation(
                ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, path),
                "main"
        );
    }
}
