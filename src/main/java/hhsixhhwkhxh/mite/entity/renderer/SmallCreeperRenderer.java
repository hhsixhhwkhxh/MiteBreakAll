package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.SmallCreeper;
import hhsixhhwkhxh.mite.entity.state.ElephantRenderState;
import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SmallCreeperRenderer extends AbstractCreeperRenderer<SmallCreeper, CreeperRenderState, CreeperModel>{
    private static final ResourceLocation CREEPER_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper.png");


    public SmallCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperModel(context.bakeLayer(ModModelLayers.SMALL_CREEPER)));
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CreeperRenderState creeperRenderState) {
        return CREEPER_LOCATION;
    }

    @Override
    public @NotNull CreeperRenderState createRenderState() {
        return new CreeperRenderState();
    }

    @Override
    protected float getShadowRadius(@NotNull CreeperRenderState creeperRenderState) {
        return super.getShadowRadius(creeperRenderState)*0.5F;
    }
}
