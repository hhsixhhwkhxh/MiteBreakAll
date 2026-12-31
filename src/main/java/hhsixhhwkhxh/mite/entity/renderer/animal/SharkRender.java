package hhsixhhwkhxh.mite.entity.renderer.animal;

import hhsixhhwkhxh.mite.entity.entities.animal.Shark;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.model.SharkModel;
import hhsixhhwkhxh.mite.entity.state.SharkRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SharkRender extends MobRenderer<Shark, SharkRenderState, SharkModel> {
    public SharkRender(EntityRendererProvider.Context context) {
        super(context, new SharkModel(context.bakeLayer(ModModelLayers.SHARK)), 0.3F);
    }


    @Override
    public @NotNull SharkRenderState createRenderState() {
        return new SharkRenderState();
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SharkRenderState renderState) {
        return SharkRenderState.texture;
    }

    @Override
    public void extractRenderState(@NotNull Shark entity, @NotNull SharkRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);

        reusedState.swimAnimationState.copyFrom(entity.swimAnimationState);
        reusedState.attackAnimationState.copyFrom(entity.attackAnimationState);
    }
}
