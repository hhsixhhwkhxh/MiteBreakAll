package hhsixhhwkhxh.mite;

import hhsixhhwkhxh.mite.datacomponent.DeprecatedMarker;
import hhsixhhwkhxh.mite.datacomponent.ModDataComponents;
import hhsixhhwkhxh.mite.entity.ModEntityTypes;
import hhsixhhwkhxh.mite.entity.renderer.animal.*;
import hhsixhhwkhxh.mite.entity.renderer.monster.creeper.ConfusedCreeperRenderer;
import hhsixhhwkhxh.mite.entity.renderer.monster.creeper.SmallCreeperRenderer;
import hhsixhhwkhxh.mite.entity.renderer.monster.creeper.SnowCreeperRenderer;
import hhsixhhwkhxh.mite.entity.renderer.monster.creeper.SplittingCreeperRenderer;
import hhsixhhwkhxh.mite.entity.renderer.monster.skeleton.MiteSkeletonRenderer;
import hhsixhhwkhxh.mite.entity.renderer.monster.spider.*;
import hhsixhhwkhxh.mite.entity.renderer.monster.zombie.BiomeZombieRenderer;
import hhsixhhwkhxh.mite.packet.ModClientPayloadHandler;
import hhsixhhwkhxh.mite.packet.ClientboundSetVitalStatMaxValuePacket;
import hhsixhhwkhxh.mite.packet.ClientboundSetWaterLevelPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = MiteBreakAll.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = MiteBreakAll.MOD_ID, value = Dist.CLIENT)
public class MiteBreakAllClient {

    private static final Component deprecatedTipComponent = Component.translatable("tooltip.item.deprecated").withColor(0XECFF1E);

    public MiteBreakAllClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        MiteBreakAll.LOGGER.info("HELLO FROM CLIENT SETUP");
        MiteBreakAll.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());


    }

    @SubscribeEvent
    static void register(RegisterClientPayloadHandlersEvent event) {
        event.register(
                ClientboundSetWaterLevelPacket.TYPE,
                ModClientPayloadHandler::handleSetWaterLevelPacket
        );

        event.register(
                ClientboundSetVitalStatMaxValuePacket.TYPE,
                ModClientPayloadHandler::handleSetVitalStatMaxValuePacket
        );
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        DeprecatedMarker deprecatedMarker = event.getItemStack().getItem().components().get(ModDataComponents.DEPRECATED_MARKER);
        if (deprecatedMarker == null || !deprecatedMarker.value()) {
            return;
        }
        List<Component> tooltip = event.getToolTip();

        tooltip.add(1,deprecatedTipComponent);

    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntityTypes.BROWN_BEAR.get(), BrownBearRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.ELEPHANT.get(), ElephantRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.COUGAR.get(), CougarRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.MALLARD.get(), MallardRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.SHARK.get(), SharkRender::new);
        event.registerEntityRenderer(ModEntityTypes.COYOTE.get(), CoyoteRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.BIOME_ZOMBIE.get(), BiomeZombieRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.CONFUSED_CREEPER.get(), ConfusedCreeperRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.SPLITTING_CREEPER.get(), SplittingCreeperRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.SMALL_CREEPER.get(), SmallCreeperRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.SNOW_CREEPER.get(), SnowCreeperRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.BIOME_SPIDER.get(), BiomeSpiderRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.COBWEB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.WOOD_SPIDER.get(), WoodSpiderRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.BLACK_WIDOW_SPIDER.get(), BlackWidowSpiderRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.DEMON_SPIDER.get(), DemonSpiderRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.PHASE_SPIDER.get(), PhaseSpiderRenderer::new);
        event.registerEntityRenderer(ModEntityTypes.MITE_SKELETON.get(), MiteSkeletonRenderer::new);
    }

}
