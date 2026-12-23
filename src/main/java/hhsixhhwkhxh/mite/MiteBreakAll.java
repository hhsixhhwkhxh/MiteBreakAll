package hhsixhhwkhxh.mite;

import cpw.mods.modlauncher.EnumerationHelper;
import hhsixhhwkhxh.mite.accessor.PlayerMixinAccessor;
import hhsixhhwkhxh.mite.custom.AnvilItemState;
import hhsixhhwkhxh.mite.custom.PlayerWaterData;
import hhsixhhwkhxh.mite.datacomponent.ModDataComponents;
import hhsixhhwkhxh.mite.datacomponent.Moisture;
import hhsixhhwkhxh.mite.datacomponent.ReachBonus;
import hhsixhhwkhxh.mite.entity.*;
import hhsixhhwkhxh.mite.entity.model.*;
import hhsixhhwkhxh.mite.entity.projectile.ThrownCobweb;
import hhsixhhwkhxh.mite.item.ModCreativeModeTabs;
import hhsixhhwkhxh.mite.packet.ClientboundSetWaterLevelPacket;
import hhsixhhwkhxh.mite.packet.ClientboundSetVitalStatMaxValuePacket;
import hhsixhhwkhxh.mite.recipe.ModRecipeSerializers;
import hhsixhhwkhxh.mite.recipe.ModRecipeTypes;
import hhsixhhwkhxh.mite.screen.LargeFurnaceScreen;
import hhsixhhwkhxh.mite.screen.MiteAnvilScreen;
import hhsixhhwkhxh.mite.screen.MiteCraftingScreen;
import hhsixhhwkhxh.mite.block.ModBlocks;
import hhsixhhwkhxh.mite.blockentity.ModBlockEntities;
import hhsixhhwkhxh.mite.item.ModItems;
import hhsixhhwkhxh.mite.menu.ModMenuTypes;
import hhsixhhwkhxh.mite.sound.ModSoundEvents;
import net.minecraft.client.model.HumanoidArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterSelectItemModelPropertyEvent;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.util.Collections;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MiteBreakAll.MOD_ID)
public class MiteBreakAll {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "mite_break_all";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final String MOD_VERSION = ModList.get().getModContainerById(MOD_ID).map(container-> container.getModInfo().getVersion().toString()).orElse("1");

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public MiteBreakAll(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        ModDataComponents.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModRecipeTypes.register(modEventBus);
        ModRecipeSerializers.register(modEventBus);
        ModEntityTypes.register(modEventBus);
        ModSoundEvents.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (MiteBreakAll) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::onRegisterMenuScreens);
        modEventBus.addListener(this::registerPayloads);
        modEventBus.addListener(this::registerSelectProperties);
        modEventBus.addListener(this::onEntityAttributeCreation);
        modEventBus.addListener(ModLayerDefinitions::onRegisterLayerDefinitions);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }



    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    private void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        // 绑定 MenuType → Screen构造器
        event.register(
                ModMenuTypes.MITE_CRAFTING_MENU.get(),
                MiteCraftingScreen::new
        );
        event.register(
                ModMenuTypes.MITE_ANVIL_MENU.get(),
                MiteAnvilScreen::new
        );
        event.register(
                ModMenuTypes.LARGE_FURNACE_MENU.get(),
                LargeFurnaceScreen::new
        );
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(MOD_VERSION);
        registrar.playBidirectional(
                ClientboundSetWaterLevelPacket.TYPE,
                ClientboundSetWaterLevelPacket.STREAM_CODEC,
                (packet,context)->{}
        );
        registrar.playBidirectional(
                ClientboundSetVitalStatMaxValuePacket.TYPE,
                ClientboundSetVitalStatMaxValuePacket.STREAM_CODEC,
                (packet,context)->{}
        );
    }

    @SubscribeEvent
    public void onFoodEaten(LivingEntityUseItemEvent.Finish event) {
        var player = event.getEntity();
        if(!(player instanceof Player)){
            return;
        }
        var stack = event.getItem();

        if(!stack.has(DataComponents.FOOD)) {
            return;
        }

        Moisture moisture;
        if(!stack.getComponents().has(ModDataComponents.MOISTURE)||(moisture=stack.getComponents().get(ModDataComponents.MOISTURE))==null){
            return;
        }

        ((PlayerMixinAccessor) player).getWaterData().addWaterLevel(moisture.value());
    }



    @SubscribeEvent
    public void onLevelChange(PlayerXpEvent.LevelChange event){
        var player = event.getEntity();

        int vitalStatMaxValue = Utils.getVitalStatMaxValue(player.experienceLevel+event.getLevels());
        
        PlayerWaterData waterData = ((PlayerMixinAccessor)player).getWaterData();

        if(player instanceof ServerPlayer serverPlayer &&waterData.getMaxWaterLevel()!=vitalStatMaxValue){
            Utils.updateVitalStat(serverPlayer);
        }
    }

    @SubscribeEvent
    public void onPlayerReborn(PlayerEvent.PlayerRespawnEvent event){
        Utils.updateVitalStat((ServerPlayer) event.getEntity());
    }

    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event){
        Utils.updateVitalStat((ServerPlayer)event.getEntity());
    }

    public void registerSelectProperties(RegisterSelectItemModelPropertyEvent event) {
        event.register(
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "anvil_stage"),
                AnvilItemState.TYPE
        );
    }

    @SubscribeEvent
    public void onItemAttributeModifier(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        ReachBonus reachBonus = stack.getComponents().get(ModDataComponents.REACH_BONUS);

        if (reachBonus==null) {
            return;
        }
        event.addModifier(Attributes.BLOCK_INTERACTION_RANGE,
                new AttributeModifier(
                        ResourceLocation.fromNamespaceAndPath(MOD_ID,"dynamic_reach_bonus"),
                        reachBonus.value(),
                        AttributeModifier.Operation.ADD_VALUE
                ),
                EquipmentSlotGroup.MAINHAND
        );
    }

    //关联实体类型与对应的属性
    private void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        event.put(ModEntityTypes.BROWN_BEAR.get(), BrownBear.createAttributes().build());
        event.put(ModEntityTypes.ELEPHANT.get(), Elephant.createAttributes().build());
        event.put(ModEntityTypes.COUGAR.get(), Cougar.createAttributes().build());
        event.put(ModEntityTypes.MALLARD.get(), Mallard.createAttributes().build());
        event.put(ModEntityTypes.SHARK.get(), Shark.createAttributes().build());
        event.put(ModEntityTypes.COYOTE.get(), Coyote.createAttributes().build());
        event.put(ModEntityTypes.BIOME_ZOMBIE.get(), BiomeZombie.createAttributes().build());
        event.put(ModEntityTypes.CONFUSED_CREEPER.get(), ConfusedCreeper.createAttributes().build());
        event.put(ModEntityTypes.SPLITTING_CREEPER.get(), SplittingCreeper.createAttributes().build());
        event.put(ModEntityTypes.SMALL_CREEPER.get(), SmallCreeper.createAttributes().build());
        event.put(ModEntityTypes.SNOW_CREEPER.get(), SnowCreeper.createAttributes().build());
        event.put(ModEntityTypes.BIOME_SPIDER.get(), BiomeSpider.createAttributes().build());
        //event.put(ModEntityTypes.COBWEB.get(), ThrownCobweb.createAttributes().build());
        event.put(ModEntityTypes.WOOD_SPIDER.get(), WoodSpider.createAttributes().build());
        event.put(ModEntityTypes.BLACK_WIDOW_SPIDER.get(), BlackWidowSpider.createAttributes().build());
        event.put(ModEntityTypes.DEMON_SPIDER.get(), DemonSpider.createAttributes().build());
        event.put(ModEntityTypes.PHASE_SPIDER.get(), PhaseSpider.createAttributes().build());
    }

    @SubscribeEvent
    public void onPlayerHurtByExplosion(ExplosionEvent.Detonate event){
        Entity sourceEntity = event.getExplosion().getDirectSourceEntity();
        if(!(sourceEntity instanceof AbstractCreeper)){
            return;
        }

        switch (sourceEntity){
            case ConfusedCreeper confusedCreeper -> {
                event.getAffectedEntities().forEach(entity -> {
                    if(entity instanceof Player player){
                        Collections.shuffle(player.getInventory().getNonEquipmentItems());
                    }
                });
            }
            case SnowCreeper snowCreeper -> {
                event.getAffectedBlocks().clear();
                event.getAffectedEntities().forEach(entity -> {
                    if(entity instanceof Player player){
                        BlockPos playerPos = player.blockPosition();
                        BlockPos.MutableBlockPos icePos = playerPos.mutable();
                        for (int offsetY = -1; offsetY <= 2; offsetY++) {
                            for (int offsetX = -3; offsetX <= 3; offsetX++) {
                                for (int offsetZ = -3; offsetZ <= 3; offsetZ++) {

                                    if((offsetY!=-1&&offsetY!=2) && (offsetX!=-3&&offsetX!=3) && (offsetZ!=-3&&offsetZ!=3)){
                                        continue;
                                    }

                                    icePos = icePos.setWithOffset(playerPos, offsetX, offsetY, offsetZ);

                                    if(snowCreeper.level().getBlockState(icePos).isAir()){
                                        snowCreeper.level().setBlockAndUpdate(icePos, ModBlocks.DRY_ICE.get().defaultBlockState());
                                    }
                                }
                            }
                        }
                    }
                });
            }
            default -> {
            }
        }


    }


}
