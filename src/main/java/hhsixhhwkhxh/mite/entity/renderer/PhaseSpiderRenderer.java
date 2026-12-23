package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.PhaseSpider;
import hhsixhhwkhxh.mite.entity.WoodSpider;
import hhsixhhwkhxh.mite.entity.model.VanillaSpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class PhaseSpiderRenderer extends AbstractSpiderRenderer<PhaseSpider, LivingEntityRenderState, VanillaSpiderModel<LivingEntityRenderState>>{
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/spider/phase_spider.png");

    public PhaseSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new VanillaSpiderModel<>(context.bakeLayer(ModModelLayers.PHASE_SPIDER)));
    }
    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull LivingEntityRenderState renderState) {
        return TEXTURE;
    }

    @Override
    public @NotNull LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

}
