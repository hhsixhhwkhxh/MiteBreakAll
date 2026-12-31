package hhsixhhwkhxh.mite.entity.renderer.monster.spider;

import hhsixhhwkhxh.mite.entity.entities.monster.spider.BiomeSpider;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.model.VanillaSpiderModel;
import hhsixhhwkhxh.mite.entity.state.BiomeSpiderRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class BiomeSpiderRenderer extends AbstractSpiderRenderer<BiomeSpider, BiomeSpiderRenderState, VanillaSpiderModel<BiomeSpiderRenderState>>{
    public BiomeSpiderRenderer(EntityRendererProvider.Context context) {
        super(context, new VanillaSpiderModel<>(context.bakeLayer(ModModelLayers.BIOME_SPIDER)));
    }
    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull BiomeSpiderRenderState renderState) {
        return renderState.variant.getTextureResourceLocation();
    }

    @Override
    public @NotNull BiomeSpiderRenderState createRenderState() {
        return new BiomeSpiderRenderState();
    }

    @Override
    public void extractRenderState(@NotNull BiomeSpider entity, @NotNull BiomeSpiderRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
        reusedState.variant = entity.getVariant();
    }
}
