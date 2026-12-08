package hhsixhhwkhxh.mite.entity.model;

import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class SplittingCreeperModel extends CreeperModel {

    private final ModelPart head;
    private final ModelPart right_front_leg;
    private final ModelPart left_front_leg;
    private final ModelPart right_hind_leg;
    private final ModelPart left_hind_leg;
    private final ModelPart bb_main;

    public SplittingCreeperModel(ModelPart root) {
        super(root);

        this.head = root.getChild("head");
        this.right_front_leg = root.getChild("right_front_leg");
        this.left_front_leg = root.getChild("left_front_leg");
        this.right_hind_leg = root.getChild("right_hind_leg");
        this.left_hind_leg = root.getChild("left_hind_leg");
        this.bb_main = root.getChild("bb_main");
    }

    public static MeshDefinition createMeshDefinition() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.0F));

        PartDefinition right_front_leg = partdefinition.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 18.0F, -4.0F));

        PartDefinition left_front_leg = partdefinition.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, 18.0F, -4.0F));

        PartDefinition right_hind_leg = partdefinition.addOrReplaceChild("right_hind_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 18.0F, 4.0F));

        PartDefinition left_hind_leg = partdefinition.addOrReplaceChild("left_hind_leg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, 18.0F, 4.0F));

        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, -18.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-5.0F, -13.0F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.0F))
                .texOffs(0, 0).addBox(-7.0F, -19.0F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.0F))
                .texOffs(0, 0).addBox(-1.0F, -10.0F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.5F))
                .texOffs(0, 0).addBox(-4.0F, -15.0F, -5.5F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-3.0F))
                .texOffs(0, 0).addBox(-2.0F, -18.0F, -5.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.5F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition child_head_large_r1 = bb_main.addOrReplaceChild("child_head_large_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.0F)), PartPose.offsetAndRotation(1.0F, -15.0F, 1.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition child_head_large_r2 = bb_main.addOrReplaceChild("child_head_large_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.0F)), PartPose.offsetAndRotation(-3.0F, -12.0F, 1.0F, 0.0F, 1.5708F, 0.0F));

        PartDefinition child_head_large_r3 = bb_main.addOrReplaceChild("child_head_large_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.0F)), PartPose.offsetAndRotation(3.0F, -8.0F, 1.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition child_head_small_r1 = bb_main.addOrReplaceChild("child_head_small_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-3.0F)), PartPose.offsetAndRotation(3.5F, -12.0F, -2.0F, 0.0F, -1.5708F, 0.0F));

        PartDefinition child_head_medium_r1 = bb_main.addOrReplaceChild("child_head_medium_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-2.5F)), PartPose.offsetAndRotation(-3.0F, -9.0F, 0.0F, 0.0F, 1.5708F, 0.0F));


        return meshdefinition;
    }
}
