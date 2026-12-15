package hhsixhhwkhxh.mite.entity;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.SpiderBaseData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class WoodSpider extends AbstractSpider{

    private static final AttributeModifier HALF_FOLLOW_RANGE = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "wood_spider_follow_range"), 14, AttributeModifier.Operation.ADD_VALUE);
    private static final AttributeModifier FULL_FOLLOW_RANGE = new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "wood_spider_follow_range"), 28, AttributeModifier.Operation.ADD_VALUE);
    boolean isHalfFollowRange = true;

    public WoodSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public boolean doHurtTarget(@NotNull ServerLevel level, @NotNull Entity source) {
        if (!super.doHurtTarget(level, source)) {
            return false;
        } else {
            if (source instanceof LivingEntity livingEntity) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.POISON, 100), this);
            }

            return true;
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 0).add(Attributes.ATTACK_DAMAGE, 0).add(Attributes.MOVEMENT_SPEED, 0.3F).add(Attributes.FOLLOW_RANGE, 0);
    }

    @Override
    protected SpiderBaseData getSpiderBaseData() {
        if(!Utils.isHardDifficulty(level()) || !Utils.inUnderground(level())){
            return new SpiderBaseData(6, 1, 5);
        }
        return new SpiderBaseData(15, 3, 10);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData) {
        isHalfFollowRange = true;
        Objects.requireNonNull(getAttribute(Attributes.FOLLOW_RANGE)).addPermanentModifier(HALF_FOLLOW_RANGE);
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
    }

    @Override
    public boolean hurtServer(@NotNull ServerLevel level, @NotNull DamageSource damageSource, float amount) {
        if(isHalfFollowRange && getHealth() < 0.65 * getMaxHealth()){
            isHalfFollowRange = false;
            var attributeInstance = getAttribute(Attributes.FOLLOW_RANGE);
            if(attributeInstance != null){
                attributeInstance.removeModifier(HALF_FOLLOW_RANGE);
                attributeInstance.addPermanentModifier(FULL_FOLLOW_RANGE);
            }

            MiteBreakAll.LOGGER.info("wood spider follow range extends = {}", Objects.requireNonNull(getAttribute(Attributes.FOLLOW_RANGE)).getValue());
        }
        return super.hurtServer(level, damageSource, amount);
    }

    @Override
    protected float getSoundVolume() {
        return 0.6F;
    }

    @Override
    public float getVoicePitch() {
        return 1.2F;
    }

    @Override
    public @Nullable ItemEntity drop(@NotNull ItemStack stack, boolean randomizeMotion, boolean includeThrower) {
        MiteBreakAll.LOGGER.info("drop stack = {}", stack);
        return super.drop(stack, randomizeMotion, includeThrower);
    }


}
