package hhsixhhwkhxh.mite.entity.renderer.monster.creeper;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.ConfusedCreeper;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.model.ConfusedCreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class ConfusedCreeperRenderer extends AbstractCreeperRenderer<ConfusedCreeper, CreeperRenderState, ConfusedCreeperModel>{
    private static final ResourceLocation CREEPER_LOCATION = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/creeper/confused_creeper.png");


    public ConfusedCreeperRenderer(EntityRendererProvider.Context context) {
        super(context, new ConfusedCreeperModel(context.bakeLayer(ModModelLayers.CONFUSED_CREEPER)));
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
