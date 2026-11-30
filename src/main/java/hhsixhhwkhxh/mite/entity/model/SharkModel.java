package hhsixhhwkhxh.mite.entity.model;

import hhsixhhwkhxh.mite.entity.animation.SharkAnimation;
import hhsixhhwkhxh.mite.entity.renderer.SharkRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import org.jetbrains.annotations.NotNull;

public class SharkModel extends EntityModel<SharkRenderState> {

    private final ModelPart head;
    private final ModelPart upper_part;
    private final ModelPart nose;
    private final ModelPart upper_teeth;
    private final ModelPart jaw;
    private final ModelPart lower_teeth;
    private final ModelPart body;
    private final ModelPart dorsal_fin;
    private final ModelPart left_pectoral_fin;
    private final ModelPart right_pectoral_fin;
    private final ModelPart tail;
    private final ModelPart main_caudal_fin;

    private final KeyframeAnimation swimAnimation;
    private final KeyframeAnimation attackAnimation;

    public SharkModel(ModelPart root) {
        super(root);

        this.head = root.getChild("head");
        this.upper_part = this.head.getChild("upper_part");
        this.nose = this.upper_part.getChild("nose");
        this.upper_teeth = this.upper_part.getChild("upper_teeth");
        this.jaw = this.head.getChild("jaw");
        this.lower_teeth = this.jaw.getChild("lower_teeth");
        this.body = root.getChild("body");
        this.dorsal_fin = this.body.getChild("dorsal_fin");
        this.left_pectoral_fin = this.body.getChild("left_pectoral_fin");
        this.right_pectoral_fin = this.body.getChild("right_pectoral_fin");
        this.tail = root.getChild("tail");
        this.main_caudal_fin = this.tail.getChild("main_caudal_fin");

        swimAnimation = SharkAnimation.swim.bake(root);
        attackAnimation = SharkAnimation.attack.bake(root);
    }
    public static MeshDefinition createMeshDefinition() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, -24.0F));

        PartDefinition upper_part = head.addOrReplaceChild("upper_part", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, 0.0F));

        PartDefinition real_head_r1 = upper_part.addOrReplaceChild("real_head_r1", CubeListBuilder.create().texOffs(78, 0).addBox(-8.0F, -19.0F, -1.0F, 16.0F, 19.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 1.0F, 1.7017F, 0.0F, 0.0F));

        PartDefinition nose = upper_part.addOrReplaceChild("nose", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, -23.0F));

        PartDefinition bottom_r1 = nose.addOrReplaceChild("bottom_r1", CubeListBuilder.create().texOffs(129, 1).addBox(-8.0F, -0.229F, -0.3254F, 16.0F, 7.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.9604F, 0.1935F, 1.1345F, 0.0F, 0.0F));

        PartDefinition top_r1 = nose.addOrReplaceChild("top_r1", CubeListBuilder.create().texOffs(68, 107).addBox(-8.0F, 0.0F, -1.0F, 16.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8331F, -0.3168F, 1.7017F, 0.0F, 0.0F));

        PartDefinition upper_teeth = upper_part.addOrReplaceChild("upper_teeth", CubeListBuilder.create().texOffs(89, 24).addBox(-6.0F, -2.25F, 2.25F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(89, 24).mirror().addBox(6.0F, -2.25F, 2.25F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 10.0F, -15.0F));

        PartDefinition left_r1 = upper_teeth.addOrReplaceChild("left_r1", CubeListBuilder.create().texOffs(10, 89).mirror().addBox(-1.0F, -3.0F, -1.0F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(10, 89).addBox(-13.0F, -3.0F, -1.0F, 0.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -1.25F, 3.0F, -3.0107F, 0.0F, 0.0F));

        PartDefinition main_r1 = upper_teeth.addOrReplaceChild("main_r1", CubeListBuilder.create().texOffs(1, 80).addBox(1.0F, -3.0F, -1.0F, 0.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 1.5708F, 1.4399F, 1.5708F));

        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offset(0.0F, 9.0F, 0.0F));

        PartDefinition lower_jaw_r1 = jaw.addOrReplaceChild("lower_jaw_r1", CubeListBuilder.create().texOffs(160, 4).addBox(-7.0F, -9.0F, -1.0F, 14.0F, 9.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition chin_r1 = jaw.addOrReplaceChild("chin_r1", CubeListBuilder.create().texOffs(55, 57).addBox(-11.0F, -3.0F, -1.0F, 12.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 0.0F, -14.0F, 0.1309F, 0.0F, 0.0F));

        PartDefinition lower_teeth = jaw.addOrReplaceChild("lower_teeth", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, -15.0F));

        PartDefinition left_r2 = lower_teeth.addOrReplaceChild("left_r2", CubeListBuilder.create().texOffs(8, 92).mirror().addBox(-1.0F, -3.0F, -1.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(8, 92).addBox(-11.0F, -3.0F, -1.0F, 0.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, -1.375F, 3.95F, -3.0107F, 0.0F, 0.0F));

        PartDefinition main_r2 = lower_teeth.addOrReplaceChild("main_r2", CubeListBuilder.create().texOffs(4, 78).addBox(1.0F, -3.0F, -1.0F, 0.0F, 3.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, 1.0F, 1.25F, 1.5708F, 1.4399F, 1.5708F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-22.0F, -20.0F, 0.0F, 22.0F, 20.0F, 33.0F, new CubeDeformation(0.0F))
                .texOffs(56, 73).addBox(-21.0F, -18.0F, -15.0F, 20.0F, 18.0F, 15.0F, new CubeDeformation(0.0F))
                .texOffs(0, 54).addBox(-20.0F, -19.0F, 33.0F, 18.0F, 16.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offset(11.0F, 24.0F, -9.0F));

        PartDefinition right_caudal_keel_r1 = body.addOrReplaceChild("right_caudal_keel_r1", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(-1.0F, 0.0F, -1.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-13.0F, -3.0F, 38.0F, 0.0F, 0.0F, 0.3054F));

        PartDefinition left_caudal_keel_r1 = body.addOrReplaceChild("left_caudal_keel_r1", CubeListBuilder.create().texOffs(0, 16).addBox(1.0F, 0.0F, -1.0F, 0.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -3.0F, 38.0F, 0.0F, 0.0F, -0.3054F));

        PartDefinition dorsal_fin = body.addOrReplaceChild("dorsal_fin", CubeListBuilder.create().texOffs(111, 39).addBox(-1.0F, -12.0F, 3.75F, 2.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(-11.0F, -15.0F, 12.0F));

        PartDefinition cube_r1 = dorsal_fin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(143, 25).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 10.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(-0.01F, -10.2501F, 7.6459F, -1.0472F, 0.0F, 0.0F));

        PartDefinition cube_r2 = dorsal_fin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(161, 22).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 8.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -8.3863F, 5.4632F, 0.7418F, 0.0F, 0.0F));

        PartDefinition cube_r3 = dorsal_fin.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(170, 28).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 12.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.0F, 1.0F, 1.0F, 1.1345F, 0.0F, 0.0F));

        PartDefinition left_pectoral_fin = body.addOrReplaceChild("left_pectoral_fin", CubeListBuilder.create(), PartPose.offset(-1.0F, -5.0F, 7.0F));

        PartDefinition cube_r4 = left_pectoral_fin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(200, 17).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8268F, -1.84F, -3.4543F, -0.3491F, 0.0F, -0.7854F));

        PartDefinition cube_r5 = left_pectoral_fin.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(216, 24).addBox(-1.7071F, -10.8949F, -4.1159F, 2.0F, 11.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(13.2035F, 13.2035F, -1.9682F, 0.3054F, 0.0F, -0.7854F));

        PartDefinition cube_r6 = left_pectoral_fin.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(225, 0).addBox(-1.0F, -19.0F, -1.0F, 2.0F, 19.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.834F, 12.834F, -5.7999F, -0.3491F, 0.0F, -0.7854F));

        PartDefinition right_pectoral_fin = body.addOrReplaceChild("right_pectoral_fin", CubeListBuilder.create(), PartPose.offset(-21.0F, -5.0F, 7.0F));

        PartDefinition cube_r7 = right_pectoral_fin.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(200, 17).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.8268F, -1.84F, -3.4543F, -0.3491F, 0.0F, 0.7854F));

        PartDefinition cube_r8 = right_pectoral_fin.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(216, 24).mirror().addBox(-0.2929F, -10.8949F, -4.1159F, 2.0F, 11.0F, 4.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(-13.2035F, 13.2035F, -1.9682F, 0.3054F, 0.0F, 0.7854F));

        PartDefinition cube_r9 = right_pectoral_fin.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(225, 0).mirror().addBox(-1.0F, -19.0F, -1.0F, 2.0F, 19.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-11.834F, 12.834F, -5.7999F, -0.3491F, 0.0F, 0.7854F));

        PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(10, 98).addBox(1.0F, 5.0F, 3.0F, 0.0F, 7.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(78, 22).addBox(0.0F, -10.0F, 0.0F, 0.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 88).addBox(-4.0F, -5.0F, -5.0F, 8.0F, 10.0F, 25.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 11.0F, 42.0F));

        PartDefinition main_caudal_fin = tail.addOrReplaceChild("main_caudal_fin", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 17.0F));

        PartDefinition cube_r10 = main_caudal_fin.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(112, 65).addBox(-1.0F, -11.0F, -1.0F, 2.0F, 11.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 9.0F, 0.8727F, 0.0F, 0.0F));

        PartDefinition cube_r11 = main_caudal_fin.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(124, 41).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 18.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, -6.1843F, 10.0988F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r12 = main_caudal_fin.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(171, 45).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 14.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.6876F, 9.5452F, -1.4399F, 0.0F, 0.0F));

        PartDefinition cube_r13 = main_caudal_fin.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(113, 27).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.0F, -5.0F, 13.4F, 0.6981F, 0.0F, 0.0F));

        PartDefinition cube_r14 = main_caudal_fin.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(129, 13).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 8.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.0F, 2.0F, 5.0F, -1.0036F, 0.0F, 0.0F));

        PartDefinition cube_r15 = main_caudal_fin.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(146, 45).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 19.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, 0.4614F, 0.5735F, -0.8727F, 0.0F, 0.0F));

        PartDefinition cube_r16 = main_caudal_fin.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(189, 49).addBox(-1.0F, -3.8874F, -14.7518F, 2.0F, 4.0F, 15.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -12.5218F, 25.5903F, 0.7985F, 0.0F, 0.0F));

        return meshdefinition;
    }

    @Override
    public void setupAnim(@NotNull SharkRenderState renderState) {
        super.setupAnim(renderState);

        swimAnimation.apply(renderState.swimAnimationState, renderState.ageInTicks);
        attackAnimation.apply(renderState.attackAnimationState, renderState.ageInTicks);
    }
}
