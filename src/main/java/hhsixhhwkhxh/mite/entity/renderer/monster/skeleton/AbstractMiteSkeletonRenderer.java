package hhsixhhwkhxh.mite.entity.renderer.monster.skeleton;

import hhsixhhwkhxh.mite.entity.entities.monster.skeleton.AbstractMiteSkeleton;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.SkeletonModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractMiteSkeletonRenderer<T extends AbstractMiteSkeleton, S extends SkeletonRenderState> extends HumanoidMobRenderer<T, S, SkeletonModel<S>> {
    public AbstractMiteSkeletonRenderer(
            EntityRendererProvider.Context context, ModelLayerLocation modelLayer, ModelLayerLocation skeletonLayer, ModelLayerLocation innerModelLayer
    ) {
        this(context, skeletonLayer, innerModelLayer, new SkeletonModel<>(context.bakeLayer(modelLayer)));
    }

    public AbstractMiteSkeletonRenderer(
        EntityRendererProvider.Context context, ModelLayerLocation skeletonLayer, ModelLayerLocation innerModelLayer, SkeletonModel<S> model
    ) {
        super(context, model, 0.5F);
        this.addLayer(
            new HumanoidArmorLayer<>(
                this, new SkeletonModel<>(context.bakeLayer(skeletonLayer)), new SkeletonModel<>(context.bakeLayer(innerModelLayer)), context.getEquipmentRenderer()
            )
        );
    }

    public void extractRenderState(@NotNull T entity, @NotNull S reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
        reusedState.isAggressive = entity.isAggressive();
        reusedState.isShaking = entity.isShaking();
        reusedState.isHoldingBow = entity.getMainHandItem().is(Items.BOW);
    }

    protected boolean isShaking(S renderState) {
        return renderState.isShaking;
    }

    @Override
    protected HumanoidModel.@NotNull ArmPose getArmPose(AbstractMiteSkeleton mob, @NotNull HumanoidArm arm) {
        return mob.getMainArm() == arm && mob.isAggressive() && mob.getMainHandItem().is(Items.BOW)
            ? HumanoidModel.ArmPose.BOW_AND_ARROW
            : HumanoidModel.ArmPose.EMPTY;
    }
}
