package hhsixhhwkhxh.mite.entity.renderer.monster.spider;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.entities.monster.spider.WoodSpider;
import hhsixhhwkhxh.mite.entity.model.VanillaSpiderModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class WoodSpiderRenderer extends AbstractSpiderRenderer<WoodSpider, LivingEntityRenderState, VanillaSpiderModel<LivingEntityRenderState>>{
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/spider/wood_spider.png");

    public WoodSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new VanillaSpiderModel<>(context.bakeLayer(ModModelLayers.WOOD_SPIDER)));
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
