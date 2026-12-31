package hhsixhhwkhxh.mite.entity.entities.monster.spider;

import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.MobBaseData;
import hhsixhhwkhxh.mite.entity.entities.projectile.ThrownCobweb;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class DemonSpider extends AbstractSpider {
    private int attackFireDuration = 0;
    private int attackSlowDuration = 100;

    public DemonSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public MobBaseData<AbstractSpider> getMobBaseData() {
        double maxHealth = 14;
        double attackInEasyMode = 4;
        boolean dimensionUnderground = Utils.isDimensionUnderground(level());
        if(dimensionUnderground){
            maxHealth = 28;
            attackInEasyMode = 5;
        }

        if(!Utils.isHardDifficulty(level())){
            setPoisoningDuration(100);
            attackSlowDuration = 50;
            return new MobBaseData<>(maxHealth, attackInEasyMode, 15);
        }

        attackFireDuration = 100;
        if(dimensionUnderground){
            attackFireDuration = 300;
            setPoisoningDuration(200);
            return new MobBaseData<>(maxHealth, 7, 40);
        }

        if(Utils.isOnSurface(this)){
            return new MobBaseData<>(maxHealth, 4, 15);
        }else{
            setPoisoningDuration(120);
            return new MobBaseData<>(maxHealth, 6, 30);
        }
    }

        @Override
    public boolean doHurtTarget(@NotNull ServerLevel level, @NotNull Entity source) {
        if (!super.doHurtTarget(level, source)) {
            return false;
        } else {
            if (source instanceof LivingEntity livingEntity) {
                livingEntity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, attackSlowDuration), this);
                livingEntity.setRemainingFireTicks(getRemainingFireTicks() + attackFireDuration);
            }

            return true;
        }
    }

    @Override
    public void performRangedAttack(LivingEntity target) {

        ThrownCobweb[] thrownCobwebs = new ThrownCobweb[]{
                new ThrownCobweb(level(), this, Items.COBWEB.getDefaultInstance()),
                new ThrownCobweb(level(), this, Items.COBWEB.getDefaultInstance()),
                new ThrownCobweb(level(), this, Items.COBWEB.getDefaultInstance())
        };

        double dx = target.getX() - this.getX();
        double dy = target.getEyeY() - 1.3 - thrownCobwebs[0].getY();
        double dz = target.getZ() - this.getZ();
        double distance = Math.sqrt(dx * dx + dz * dz);

        Vec3 oldTargetPos = webAttackGoal.getOldTargetPos();

        if(oldTargetPos != null){
            double flyTime = distance/(1.6F);

            dx += (target.getX()-oldTargetPos.x)*flyTime;
            dz += (target.getZ()-oldTargetPos.z)*flyTime;

        }

        if (this.level() instanceof ServerLevel serverlevel) {
            for (int i = 0; i < 2; i++) {
                thrownCobwebs[i].setRemainingFireTicks(2000);
                Projectile.spawnProjectileUsingShoot(
                        thrownCobwebs[i], serverlevel, Items.COBWEB.getDefaultInstance(), dx + getRandom().nextInt(5) - 2, dy + distance * 0.1F, dz + getRandom().nextInt(5) - 2, 1.6F, 0
                );
            }

            thrownCobwebs[2].setRemainingFireTicks(2000);
            Projectile.spawnProjectileUsingShoot(
                    thrownCobwebs[2], serverlevel, Items.COBWEB.getDefaultInstance(), dx, dy + distance * 0.1F, dz, 1.6F, 0
            );
        }

        this.playSound(SoundEvents.SKELETON_SHOOT, 2.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData) {
        setTrueDamageChecker((targetEntity, damage)->{
            if(targetEntity instanceof LivingEntity targetLiving){
                if(targetLiving.isOnFire() || targetLiving.hasEffect(MobEffects.POISON) || targetLiving.hasEffect(MobEffects.SLOWNESS)){
                    damage.set(1);
                    return true;
                }
            }
            return false;

        });
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
    }

    //南亭的钥匙
//    @Override
//    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
//        return ModSoundEvents.DEMON_SPIDER_HURT.get();
//    }
//
//    @Override
//    protected @NotNull SoundEvent getDeathSound() {
//        return ModSoundEvents.DEMON_SPIDER_DEATH.get();
//    }
//
//    @Override
//    protected SoundEvent getAmbientSound() {
//        return ModSoundEvents.DEMON_SPIDER_SAY.get();
//    }
}
