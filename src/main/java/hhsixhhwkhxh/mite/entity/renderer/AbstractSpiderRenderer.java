package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.entity.AbstractSpider;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.SpiderEyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Spider;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractSpiderRenderer<MOB extends AbstractSpider, RENDER_STATE extends LivingEntityRenderState, MODEL extends EntityModel<RENDER_STATE>> extends MobRenderer<MOB, RENDER_STATE, MODEL> {
    private static final RenderType SPIDER_EYES = RenderType.eyes(ResourceLocation.withDefaultNamespace("textures/entity/spider_eyes.png"));


    public AbstractSpiderRenderer(EntityRendererProvider.Context context, MODEL model) {
        super(context, model, 0.8F);
        this.addLayer(new EyesLayer<>(this) {
            @Override
            public @NotNull RenderType renderType() {
                return SPIDER_EYES;
            }
        });
    }

    @Override
    protected float getFlipDegrees() {
        return 180.0F;
    }

    @Override
    public abstract @NotNull ResourceLocation getTextureLocation(@NotNull RENDER_STATE renderState);


    public abstract @NotNull RENDER_STATE createRenderState();

    public void extractRenderState(@NotNull MOB entity, @NotNull RENDER_STATE reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);
    }
}
