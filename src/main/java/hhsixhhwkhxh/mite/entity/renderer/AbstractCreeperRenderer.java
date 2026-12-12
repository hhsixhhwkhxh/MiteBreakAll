package hhsixhhwkhxh.mite.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import hhsixhhwkhxh.mite.entity.AbstractCreeper;
import hhsixhhwkhxh.mite.entity.state.ElephantRenderState;
import net.minecraft.client.model.CreeperModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.CreeperRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractCreeperRenderer<C extends AbstractCreeper, R extends CreeperRenderState, M extends CreeperModel> extends MobRenderer<C, R, M> {

    public AbstractCreeperRenderer(EntityRendererProvider.Context context, M CreeperModel) {
        super(context, CreeperModel, 0.5F);
        //this.addLayer(new CreeperPowerLayer(this, context.getModelSet()));
    }

    protected void scale(CreeperRenderState creeperRenderState, PoseStack poseStack) {
        float swelling = creeperRenderState.swelling;
        float f1 = 1.0F + Mth.sin(swelling * 100.0F) * swelling * 0.01F;
        swelling = Mth.clamp(swelling, 0.0F, 1.0F);
        swelling *= swelling;
        swelling *= swelling;
        float f2 = (1.0F + swelling * 0.4F) * f1;
        float f3 = (1.0F + swelling * 0.1F) / f1;
        poseStack.scale(f2, f3, f2);
    }

    protected float getWhiteOverlayProgress(CreeperRenderState creeperRenderState) {
        float f = creeperRenderState.swelling;
        return (int)(f * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(f, 0.5F, 1.0F);
    }

    public abstract @NotNull ResourceLocation getTextureLocation(@NotNull R creeperRenderState);

    public abstract @NotNull R createRenderState();

    public void extractRenderState(@NotNull C creeper, @NotNull R creeperRenderState, float partialTick) {
        super.extractRenderState(creeper, creeperRenderState, partialTick);
        creeperRenderState.swelling = creeper.getSwelling(partialTick);
        creeperRenderState.isPowered = creeper.isPowered();
    }

    @Override
    protected float getShadowRadius(@NotNull R creeperRenderState) {
        return super.getShadowRadius(creeperRenderState);
    }
}
