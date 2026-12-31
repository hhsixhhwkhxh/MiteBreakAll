package hhsixhhwkhxh.mite.entity.renderer.monster.skeleton;

import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.entities.monster.skeleton.MiteSkeleton;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AbstractSkeletonRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Skeleton;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class MiteSkeletonRenderer extends AbstractMiteSkeletonRenderer<MiteSkeleton, SkeletonRenderState> {
    private static final ResourceLocation SKELETON_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/skeleton/skeleton.png");

    public MiteSkeletonRenderer(EntityRendererProvider.Context context) {
        super(context, ModModelLayers.MITE_SKELETON, ModModelLayers.MITE_SKELETON_INNER_ARMOR, ModModelLayers.MITE_SKELETON_OUTER_ARMOR);
    }

    public @NotNull ResourceLocation getTextureLocation(@NotNull SkeletonRenderState renderState) {
        return SKELETON_LOCATION;
    }

    public @NotNull SkeletonRenderState createRenderState() {
        return new SkeletonRenderState();
    }
}
