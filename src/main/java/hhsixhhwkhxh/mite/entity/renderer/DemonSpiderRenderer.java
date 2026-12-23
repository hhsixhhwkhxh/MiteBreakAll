package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.DemonSpider;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.WoodSpider;
import hhsixhhwkhxh.mite.entity.model.VanillaSpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class DemonSpiderRenderer extends AbstractSpiderRenderer<DemonSpider, LivingEntityRenderState, VanillaSpiderModel<LivingEntityRenderState>>{
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/spider/demon_spider.png");

    public DemonSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new VanillaSpiderModel<>(context.bakeLayer(ModModelLayers.DEMON_SPIDER)));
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
