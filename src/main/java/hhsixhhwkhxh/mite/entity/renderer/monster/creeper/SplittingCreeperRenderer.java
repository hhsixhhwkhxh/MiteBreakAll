package hhsixhhwkhxh.mite.entity.renderer.monster.creeper;

import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.SplittingCreeper;
import hhsixhhwkhxh.mite.entity.model.SplittingCreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SplittingCreeperRenderer extends AbstractCreeperRenderer<SplittingCreeper, CreeperRenderState, SplittingCreeperModel>{
    private static final ResourceLocation CREEPER_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper.png");


    public SplittingCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new SplittingCreeperModel(context.bakeLayer(ModModelLayers.SPLITTING_CREEPER)));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CreeperRenderState creeperRenderState) {
        return CREEPER_LOCATION;
    }

    @Override
    public @NotNull CreeperRenderState createRenderState() {
        return new CreeperRenderState();
    }
}
