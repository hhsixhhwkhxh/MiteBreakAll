package hhsixhhwkhxh.mite.entity.model;

import hhsixhhwkhxh.mite.entity.state.CoyoteRenderState;
import net.minecraft.client.model.BabyModelTransform;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class CoyoteModel extends EntityModel<CoyoteRenderState> {

    public static final MeshTransformer BABY_TRANSFORMER = new BabyModelTransform(true,10,2,2,1.5F,12, Set.of("head"));

    private final ModelPart head;
    private final ModelPart left_ear;
    private final ModelPart right_ear;
    private final ModelPart nose;
    private final ModelPart body;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart tail;

    public CoyoteModel(ModelPart root) {
        super(root);

        this.head = root.getChild("head");
        this.left_ear = this.head.getChild("left_ear");
        this.right_ear = this.head.getChild("right_ear");
        this.nose = this.head.getChild("nose");
        this.body = root.getChild("body");
        this.rightFrontLeg = this.body.getChild("right_front_leg");
        this.leftFrontLeg = this.body.getChild("left_front_leg");
        this.rightHindLeg = this.body.getChild("right_hind_leg");
        this.leftHindLeg = this.body.getChild("left_hind_leg");
        this.tail = this.body.getChild("tail");
    }

    public static MeshDefinition createMeshDefinition() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 12).addBox(-3.5F, -5.6F, -2.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 8.125F, -12.0F));

        PartDefinition jaw_r1 = head.addOrReplaceChild("jaw_r1", CubeListBuilder.create().texOffs(0, 7).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0F, -2.75F, -4.0F, 0.0F, 0.0F, -3.1416F));

        PartDefinition neck_r1 = head.addOrReplaceChild("neck_r1", CubeListBuilder.create().texOffs(39, 24).addBox(-3.0F, -5.0F, -1.0F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F));

        PartDefinition left_ear = head.addOrReplaceChild("left_ear", CubeListBuilder.create(), PartPose.offset(4.0F, -5.0F, 1.5F));

        PartDefinition tip_r1 = left_ear.addOrReplaceChild("tip_r1", CubeListBuilder.create().texOffs(1, 0).mirror().addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1895F, -1.5623F, 0.0F, 0.0F, 0.0F, 0.48F));

        PartDefinition root_r1 = left_ear.addOrReplaceChild("root_r1", CubeListBuilder.create().texOffs(0, 2).mirror().addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.48F));

        PartDefinition right_ear = head.addOrReplaceChild("right_ear", CubeListBuilder.create(), PartPose.offset(-6.0F, -5.0F, 1.5F));

        PartDefinition tip_r2 = right_ear.addOrReplaceChild("tip_r2", CubeListBuilder.create().texOffs(1, 0).addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1895F, -1.5623F, 0.0F, 0.0F, 0.0F, -0.48F));

        PartDefinition root_r2 = right_ear.addOrReplaceChild("root_r2", CubeListBuilder.create().texOffs(0, 2).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.48F));

        PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(10, 7).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(8, 0).addBox(-0.5F, -1.75F, -1.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -2.0F, -4.0F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 48).addBox(-6.0F, -7.0F, -1.0F, 7.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(34, 34).addBox(-6.0F, -7.0F, 8.0F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 14.125F, -7.0F));

        PartDefinition chest_r1 = body.addOrReplaceChild("chest_r1", CubeListBuilder.create().texOffs(41, 17).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.0F, -1.5F, -1.0F, 0.1745F, 0.0F, 0.0F));

        PartDefinition neck_r2 = body.addOrReplaceChild("neck_r2", CubeListBuilder.create().texOffs(38, 9).addBox(-2.0F, -3.0F, -1.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -6.0F, -1.0F, -0.4363F, 0.0F, 0.0F));

        PartDefinition right_front_leg = body.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(1, 50).addBox(-1.0F, 3.9128F, -1.0038F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.01F))
                .texOffs(13, 37).addBox(-0.99F, 11.6472F, -2.3854F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offset(-5.75F, -4.0F, 2.25F));

        PartDefinition ankle_r1 = right_front_leg.addOrReplaceChild("ankle_r1", CubeListBuilder.create().texOffs(1, 45).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 11.7667F, -0.3768F, -0.1309F, 0.0F, 0.0F));

        PartDefinition thigh_r1 = right_front_leg.addOrReplaceChild("thigh_r1", CubeListBuilder.create().texOffs(1, 57).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

        PartDefinition left_front_leg = body.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(1, 50).mirror().addBox(-1.0F, 3.9128F, -1.0038F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.01F)).mirror(false)
                .texOffs(13, 37).mirror().addBox(-1.01F, 11.6472F, -2.3854F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(0.75F, -4.0F, 2.25F));

        PartDefinition ankle_r2 = left_front_leg.addOrReplaceChild("ankle_r2", CubeListBuilder.create().texOffs(1, 45).mirror().addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.01F, 11.7667F, -0.3768F, -0.1309F, 0.0F, 0.0F));

        PartDefinition thigh_r2 = left_front_leg.addOrReplaceChild("thigh_r2", CubeListBuilder.create().texOffs(1, 57).mirror().addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

        PartDefinition right_hind_leg = body.addOrReplaceChild("right_hind_leg", CubeListBuilder.create().texOffs(13, 47).addBox(-0.25F, -1.75F, -1.0F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(13, 37).addBox(-0.24F, 11.3972F, -1.1354F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offset(-6.5F, -3.75F, 12.0F));

        PartDefinition ankle_r3 = right_hind_leg.addOrReplaceChild("ankle_r3", CubeListBuilder.create().texOffs(1, 45).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.76F, 11.5167F, 0.8732F, -0.1309F, 0.0F, 0.0F));

        PartDefinition calf_r1 = right_hind_leg.addOrReplaceChild("calf_r1", CubeListBuilder.create().texOffs(13, 56).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.75F, 9.0004F, 0.853F, 0.1745F, 0.0F, 0.0F));

        PartDefinition left_hind_leg = body.addOrReplaceChild("left_hind_leg", CubeListBuilder.create().texOffs(13, 47).mirror().addBox(-1.75F, -1.75F, -1.0F, 2.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(13, 37).mirror().addBox(-1.76F, 11.3972F, -1.1354F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offset(1.5F, -3.75F, 12.0F));

        PartDefinition ankle_r4 = left_hind_leg.addOrReplaceChild("ankle_r4", CubeListBuilder.create().texOffs(1, 45).mirror().addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(-0.76F, 11.5167F, 0.8732F, -0.1309F, 0.0F, 0.0F));

        PartDefinition calf_r2 = left_hind_leg.addOrReplaceChild("calf_r2", CubeListBuilder.create().texOffs(13, 56).mirror().addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 3.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.75F, 9.0004F, 0.853F, 0.1745F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(-2.5F, -2.5F, 17.0F));

        PartDefinition tip_r3 = tail.addOrReplaceChild("tip_r3", CubeListBuilder.create().texOffs(21, 4).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.75F, -1.5F, -0.829F, 0.0F, 0.0F));

        PartDefinition root_r3 = tail.addOrReplaceChild("root_r3", CubeListBuilder.create().texOffs(1, 57).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7418F, 0.0F, 0.0F));

        return meshdefinition;
    }


    @Override
    public void setupAnim(@NotNull CoyoteRenderState renderState) {
        super.setupAnim(renderState);

        float walkAnimationPos = renderState.walkAnimationPos;
        float walkAnimationSpeed = renderState.walkAnimationSpeed;

        this.rightHindLeg.xRot = Mth.cos(walkAnimationPos * 0.6662F) * 1.4F * walkAnimationSpeed;
        this.leftHindLeg.xRot = Mth.cos(walkAnimationPos * 0.6662F + (float) Math.PI) * 1.4F * walkAnimationSpeed;
        this.rightFrontLeg.xRot = Mth.cos(walkAnimationPos * 0.6662F + (float) Math.PI) * 1.4F * walkAnimationSpeed;
        this.leftFrontLeg.xRot = Mth.cos(walkAnimationPos * 0.6662F) * 1.4F * walkAnimationSpeed;

        this.head.xRot = renderState.xRot * (float) (Math.PI / 180.0);
        this.head.yRot = renderState.yRot * (float) (Math.PI / 180.0);


    }
}
