package hhsixhhwkhxh.mite.entity;

import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.SpiderBaseData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class BlackWidowSpider extends WoodSpider{
    private int poisoningDuration = 200;
    public BlackWidowSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected SpiderBaseData getSpiderBaseData() {
        if(Utils.isHardDifficulty(level()) && Utils.inOverworld(level())){
            poisoningDuration = 1200;
            return new SpiderBaseData(30, 5, 20);
        }
        return new SpiderBaseData(6, 1, 8);
    }

    @Override
    public boolean doHurtTarget(@NotNull ServerLevel level, @NotNull Entity source) {

        float damage = (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        ItemStack itemstack = this.getWeaponItem();
        DamageSource damageSource = Optional.ofNullable(itemstack.getItem().getDamageSource(this)).orElseGet(
                ()->{
                    if(source instanceof LivingEntity targetLiving && targetLiving.hasEffect(MobEffects.POISON)){
                        return this.damageSources().source(DamageTypes.INDIRECT_MAGIC, this);
                    }
                    return this.damageSources().mobAttack(this);
                }

        );
        damage = EnchantmentHelper.modifyDamage(level, itemstack, source, damageSource, damage);
        damage += itemstack.getItem().getAttackDamageBonus(source, damage, damageSource);
        boolean hurtSuccess = source.hurtServer(level, damageSource, damage);
        if (hurtSuccess) {
            float knockbackStrength = this.getKnockback(source, damageSource);
            if (knockbackStrength > 0.0F && source instanceof LivingEntity livingentity) {
                livingentity.knockback(knockbackStrength * 0.5F, Mth.sin(this.getYRot() * (float) (Math.PI / 180.0)), -Mth.cos(this.getYRot() * (float) (Math.PI / 180.0)));
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.6, 1.0, 0.6));
            }

            if (source instanceof LivingEntity targetLiving) {
                itemstack.hurtEnemy(targetLiving, this);
                targetLiving.addEffect(new MobEffectInstance(MobEffects.POISON, poisoningDuration), this);
            }

            EnchantmentHelper.doPostAttackEffects(level, source, damageSource);
            this.setLastHurtMob(source);
            this.playAttackSound();
        }

        return hurtSuccess;

    }

    @Override
    public float getLightLevelDependentMagicValue() {
        return 0F;
    }
}
