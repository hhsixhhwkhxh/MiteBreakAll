package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.SnowCreeper;
import hhsixhhwkhxh.mite.entity.SplittingCreeper;
import hhsixhhwkhxh.mite.entity.model.SplittingCreeperModel;
import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SnowCreeperRenderer extends AbstractCreeperRenderer<SnowCreeper, CreeperRenderState, CreeperModel>{
    private static final ResourceLocation CREEPER_LOCATION = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/creeper/snow_creeper.png");


    public SnowCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new CreeperModel(context.bakeLayer(ModModelLayers.SNOW_CREEPER)));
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
