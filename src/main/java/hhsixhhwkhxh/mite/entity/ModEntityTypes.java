package hhsixhhwkhxh.mite.entity;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.entities.animal.*;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.ConfusedCreeper;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.SmallCreeper;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.SnowCreeper;
import hhsixhhwkhxh.mite.entity.entities.monster.creeper.SplittingCreeper;
import hhsixhhwkhxh.mite.entity.entities.monster.skeleton.MiteSkeleton;
import hhsixhhwkhxh.mite.entity.entities.monster.spider.*;
import hhsixhhwkhxh.mite.entity.entities.monster.zombie.BiomeZombie;
import hhsixhhwkhxh.mite.entity.entities.projectile.ThrownCobweb;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Skeleton;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(MiteBreakAll.MOD_ID);

    public static final Supplier<EntityType<BrownBear>> BROWN_BEAR = ENTITY_TYPES.register("brown_bear",()->EntityType.Builder.of(BrownBear::new, MobCategory.CREATURE)
            .sized(1.4F, 1.4F).clientTrackingRange(10)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "brown_bear")
    )));

    public static final Supplier<EntityType<Elephant>> ELEPHANT = ENTITY_TYPES.register("elephant",()->EntityType.Builder.of(Elephant::new, MobCategory.CREATURE)
            .sized(1.8F, 2.6F).clientTrackingRange(10)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "elephant")
    )));

    public static final Supplier<EntityType<Cougar>> COUGAR = ENTITY_TYPES.register("cougar",()->EntityType.Builder.of(Cougar::new, MobCategory.CREATURE)
            .sized(1F, 1F).clientTrackingRange(10)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "cougar")
            )));

    public static final Supplier<EntityType<Mallard>> MALLARD = ENTITY_TYPES.register("mallard",()->EntityType.Builder.of(Mallard::new, MobCategory.CREATURE)
            .sized(0.4F, 0.7F).clientTrackingRange(10).eyeHeight(0.644F)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "mallard")
            )));

    public static final Supplier<EntityType<Shark>> SHARK = ENTITY_TYPES.register("shark",()->EntityType.Builder.of(Shark::new, MobCategory.CREATURE)
            .sized(2.4F, 1.4F).clientTrackingRange(10)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "shark")
            )));

    public static final Supplier<EntityType<Coyote>> COYOTE = ENTITY_TYPES.register("coyote",()->EntityType.Builder.of(Coyote::new, MobCategory.CREATURE)
            .sized(1F, 1F).clientTrackingRange(10)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "coyote")
            )));

    public static final Supplier<EntityType<BiomeZombie>> BIOME_ZOMBIE = ENTITY_TYPES.register(
            "biome_zombie",()->
            EntityType.Builder.of(BiomeZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.74F)
                    .passengerAttachments(2.0125F)
                    .ridingOffset(-0.7F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "biome_zombie")))
    );

    public static final Supplier<EntityType<ConfusedCreeper>> CONFUSED_CREEPER = ENTITY_TYPES.register(
            "confused_creeper", ()-> EntityType.Builder.of(ConfusedCreeper::new, MobCategory.MONSTER).sized(0.6F, 1.7F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "confused_creeper")))
    );

    public static final Supplier<EntityType<SplittingCreeper>> SPLITTING_CREEPER = ENTITY_TYPES.register(
            "splitting_creeper", ()-> EntityType.Builder.of(SplittingCreeper::new, MobCategory.MONSTER).sized(0.6F, 1.7F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "splitting_creeper")))
    );

    public static final Supplier<EntityType<SmallCreeper>> SMALL_CREEPER = ENTITY_TYPES.register(
            "small_creeper", ()-> EntityType.Builder.of(SmallCreeper::new, MobCategory.MONSTER).sized(0.6F, 0.85F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "small_creeper")))
    );

    public static final Supplier<EntityType<SnowCreeper>> SNOW_CREEPER = ENTITY_TYPES.register(
            "snow_creeper", ()-> EntityType.Builder.of(SnowCreeper::new, MobCategory.MONSTER).sized(0.6F, 1.7F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "snow_creeper")))
    );

    public static final Supplier<EntityType<BiomeSpider>> BIOME_SPIDER = ENTITY_TYPES.register(
            "biome_spider",
            ()->EntityType.Builder.of(BiomeSpider::new, MobCategory.MONSTER).sized(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(0.765F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "biome_spider")))
    );

    public static final Supplier<EntityType<ThrownCobweb>> COBWEB = ENTITY_TYPES.register(
            "cobweb", ()->EntityType.Builder.<ThrownCobweb>of(ThrownCobweb::new, MobCategory.MISC).noLootTable().sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "cobweb")))
    );

    public static final Supplier<EntityType<WoodSpider>> WOOD_SPIDER = ENTITY_TYPES.register(
            "wood_spider",
            ()->EntityType.Builder.of(WoodSpider::new, MobCategory.MONSTER).sized(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(0.765F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "wood_spider")))
    );

    public static final Supplier<EntityType<BlackWidowSpider>> BLACK_WIDOW_SPIDER = ENTITY_TYPES.register(
            "black_widow_spider",
            ()->EntityType.Builder.of(BlackWidowSpider::new, MobCategory.MONSTER).sized(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(0.765F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "black_widow_spider")))
    );

    public static final Supplier<EntityType<DemonSpider>> DEMON_SPIDER = ENTITY_TYPES.register(
            "demon_spider",
            ()->EntityType.Builder.of(DemonSpider::new, MobCategory.MONSTER).sized(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(0.765F).clientTrackingRange(8).fireImmune()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "demon_spider")))
    );

    public static final Supplier<EntityType<PhaseSpider>> PHASE_SPIDER = ENTITY_TYPES.register(
            "phase_spider",
            ()->EntityType.Builder.of(PhaseSpider::new, MobCategory.MONSTER).sized(1.4F, 0.9F).eyeHeight(0.65F).passengerAttachments(0.765F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "phase_spider")))
    );

    public static final Supplier<EntityType<MiteSkeleton>> MITE_SKELETON = ENTITY_TYPES.register(
            "mite_skeleton",
            () ->EntityType.Builder.of(MiteSkeleton::new, MobCategory.MONSTER).sized(0.6F, 1.99F).eyeHeight(1.74F).ridingOffset(-0.7F).clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "mite_skeleton")))
    );

    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }
}
