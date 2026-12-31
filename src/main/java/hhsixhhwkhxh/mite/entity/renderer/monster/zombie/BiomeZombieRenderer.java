package hhsixhhwkhxh.mite.entity.renderer.monster.zombie;

import hhsixhhwkhxh.mite.entity.entities.monster.zombie.BiomeZombie;
import hhsixhhwkhxh.mite.entity.model.BiomeZombieModel;
import hhsixhhwkhxh.mite.entity.ModModelLayers;
import hhsixhhwkhxh.mite.entity.state.BiomeZombieRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class BiomeZombieRenderer extends AbstractZombieRenderer<BiomeZombie, BiomeZombieRenderState, BiomeZombieModel> {


    public BiomeZombieRenderer(EntityRendererProvider.Context context) {
        this(
                context,
                ModModelLayers.BIOME_ZOMBIE,
                ModModelLayers.BIOME_ZOMBIE_BABY,
                ModModelLayers.BIOME_ZOMBIE_INNER_ARMOR,
                ModModelLayers.BIOME_ZOMBIE_OUTER_ARMOR,
                ModModelLayers.BIOME_ZOMBIE_BABY_INNER_ARMOR,
                ModModelLayers.BIOME_ZOMBIE_BABY_OUTER_ARMOR
        );
        
    }

    public @NotNull BiomeZombieRenderState createRenderState() {
        return new BiomeZombieRenderState();
    }

    public BiomeZombieRenderer(
            EntityRendererProvider.Context context,
            ModelLayerLocation adultModel,
            ModelLayerLocation babyModel,
            ModelLayerLocation innerModel,
            ModelLayerLocation outerModel,
            ModelLayerLocation innerModelBaby,
            ModelLayerLocation outerModelBaby
    ) {
        super(
                context,
                new BiomeZombieModel(context.bakeLayer(adultModel)),
                new BiomeZombieModel(context.bakeLayer(babyModel)),
                new BiomeZombieModel(context.bakeLayer(innerModel)),
                new BiomeZombieModel(context.bakeLayer(outerModel)),
                new BiomeZombieModel(context.bakeLayer(innerModelBaby)),
                new BiomeZombieModel(context.bakeLayer(outerModelBaby))
        );

    }

    @Override
    public void extractRenderState(@NotNull BiomeZombie entity, @NotNull BiomeZombieRenderState reusedState, float partialTick) {
        super.extractRenderState(entity, reusedState, partialTick);

        reusedState.variant = entity.getVariant();
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(BiomeZombieRenderState renderState) {
        return renderState.variant == null ? MissingTextureAtlasSprite.getLocation() : renderState.variant.getTextureResourceLocation();
    }
}
