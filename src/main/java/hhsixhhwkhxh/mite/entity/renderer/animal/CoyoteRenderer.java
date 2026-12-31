package hhsixhhwkhxh.mite.entity.renderer.animal;

import hhsixhhwkhxh.mite.entity.entities.animal.Coyote;
import hhsixhhwkhxh.mite.entity.model.CoyoteModel;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.state.CoyoteRenderState;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class CoyoteRenderer extends AgeableMobRenderer<Coyote, CoyoteRenderState, CoyoteModel> {
    public CoyoteRenderer(EntityRendererProvider.Context context) {
        super(context, new CoyoteModel(context.bakeLayer(ModModelLayers.COYOTE)), new CoyoteModel(context.bakeLayer(ModModelLayers.COYOTE_BABY)), 0.5F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CoyoteRenderState renderState) {
        return CoyoteRenderState.texture;
    }

    @Override
    public @NotNull CoyoteRenderState createRenderState() {
        return new CoyoteRenderState();
    }
}
