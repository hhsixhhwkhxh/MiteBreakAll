package hhsixhhwkhxh.mite.entity;

import hhsixhhwkhxh.mite.entity.entities.monster.skeleton.MiteSkeleton;
import hhsixhhwkhxh.mite.entity.model.*;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.monster.Creeper;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class ModLayerDefinitions {
    private static final CubeDeformation FISH_PATTERN_DEFORMATION = new CubeDeformation(0.008F);
    public static final CubeDeformation OUTER_ARMOR_DEFORMATION = new CubeDeformation(1.0F);
    public static final CubeDeformation INNER_ARMOR_DEFORMATION = new CubeDeformation(0.5F);


    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(
                ModModelLayers.BROWN_BEAR,
                ()-> BrownBearModel.createBodyLayer(false)
        );
        event.registerLayerDefinition(
                ModModelLayers.BROWN_BEAR_BABY,
                ()->BrownBearModel.createBodyLayer(true)
        );

        event.registerLayerDefinition(
                ModModelLayers.ELEPHANT,
                ()-> LayerDefinition.create(ElephantModel.createMeshDefinition(), 128, 256)
        );

        event.registerLayerDefinition(
                ModModelLayers.ELEPHANT_BABY,
                ()->LayerDefinition.create(ElephantModel.createMeshDefinition().apply(ElephantModel.BABY_TRANSFORMER), 128, 256)
        );

        event.registerLayerDefinition(
                ModModelLayers.COUGAR,
                ()->LayerDefinition.create(CougarModel.createMeshDefinition(), 64, 64)
        );

        event.registerLayerDefinition(
                ModModelLayers.COUGAR_BABY,
                ()->LayerDefinition.create(CougarModel.createMeshDefinition().apply(CougarModel.BABY_TRANSFORMER), 64, 64)
        );

        event.registerLayerDefinition(
                ModModelLayers.MALLARD,
                ()->LayerDefinition.create(MallardModel.createMeshDefinition(), 32, 32)
        );

        event.registerLayerDefinition(
                ModModelLayers.SHARK,
                ()->LayerDefinition.create(SharkModel.createMeshDefinition(), 256, 256)
        );

        event.registerLayerDefinition(
                ModModelLayers.COYOTE,
                ()->LayerDefinition.create(CoyoteModel.createMeshDefinition(), 64, 64)
        );

        event.registerLayerDefinition(
                ModModelLayers.COYOTE_BABY,
                ()->LayerDefinition.create(CoyoteModel.createMeshDefinition().apply(CoyoteModel.BABY_TRANSFORMER), 64, 64)
        );

        LayerDefinition zombieDefinition = LayerDefinition.create(HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F), 64, 64);

        LayerDefinition humanoidOuterDefinition = LayerDefinition.create(HumanoidArmorModel.createBodyLayer(OUTER_ARMOR_DEFORMATION), 64, 32);

        LayerDefinition humanoidInnerDefinition = LayerDefinition.create(HumanoidArmorModel.createBodyLayer(INNER_ARMOR_DEFORMATION), 64, 32);


        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE,
                ()->zombieDefinition
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE_INNER_ARMOR,
                ()->humanoidInnerDefinition
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE_OUTER_ARMOR,
                ()->humanoidOuterDefinition
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE_BABY,
                ()->zombieDefinition.apply(HumanoidModel.BABY_TRANSFORMER)
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE_BABY_INNER_ARMOR,
                ()->humanoidInnerDefinition.apply(HumanoidModel.BABY_TRANSFORMER)
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_ZOMBIE_BABY_OUTER_ARMOR,
                ()->humanoidOuterDefinition.apply(HumanoidModel.BABY_TRANSFORMER)
        );

        event.registerLayerDefinition(
                ModModelLayers.CONFUSED_CREEPER,
                ()->LayerDefinition.create(ConfusedCreeperModel.createMeshDefinition(), 64, 32)
        );

        event.registerLayerDefinition(
                ModModelLayers.SPLITTING_CREEPER,
                ()->LayerDefinition.create(SplittingCreeperModel.createMeshDefinition(), 64, 32)
        );

        event.registerLayerDefinition(
                ModModelLayers.SMALL_CREEPER,
                ()->CreeperModel.createBodyLayer(CubeDeformation.NONE).apply(HumanoidModel.BABY_TRANSFORMER)
        );

        event.registerLayerDefinition(
                ModModelLayers.SNOW_CREEPER,
                ()->CreeperModel.createBodyLayer(CubeDeformation.NONE)
        );

        event.registerLayerDefinition(
                ModModelLayers.BIOME_SPIDER,
                SpiderModel::createSpiderBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.WOOD_SPIDER,
                SpiderModel::createSpiderBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.BLACK_WIDOW_SPIDER,
                SpiderModel::createSpiderBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.DEMON_SPIDER,
                SpiderModel::createSpiderBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.PHASE_SPIDER,
                SpiderModel::createSpiderBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.MITE_SKELETON,
                SkeletonModel::createBodyLayer
        );

        event.registerLayerDefinition(
                ModModelLayers.MITE_SKELETON_INNER_ARMOR,
                ()->humanoidInnerDefinition
        );

        event.registerLayerDefinition(
                ModModelLayers.MITE_SKELETON_OUTER_ARMOR,
                ()->humanoidOuterDefinition
        );
    }
}
