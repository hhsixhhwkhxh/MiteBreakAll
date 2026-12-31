package hhsixhhwkhxh.mite.entity.entities.monster.spider;

import com.google.common.util.concurrent.AtomicDouble;
import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.MobBaseData;
import hhsixhhwkhxh.mite.entity.entities.IEnvironmentScaledMob;
import hhsixhhwkhxh.mite.entity.goal.RangedWebAttackGoal;
import hhsixhhwkhxh.mite.entity.entities.projectile.ThrownCobweb;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.function.BiFunction;

public abstract class AbstractSpider extends Monster implements IEnvironmentScaledMob<AbstractSpider> {
    private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(AbstractSpider.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> DATA_WEB_COUNT = SynchedEntityData.defineId(AbstractSpider.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ATTACK_TIME = SynchedEntityData.defineId(AbstractSpider.class, EntityDataSerializers.INT);

    //attackTime
    private static final float SPIDER_SPECIAL_EFFECT_CHANCE = 0.1F;

    protected final RangedWebAttackGoal<AbstractSpider> webAttackGoal = new RangedWebAttackGoal<>(this, 1F, 8F);

    private int dropExp = 0;

    private BiFunction<Entity, AtomicDouble, Boolean> trueDamageChecker = null;

    private int poisoningDuration = 0;

    public AbstractSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
        this.goalSelector.addGoal(3, webAttackGoal);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Armadillo.class, 6.0F, 1.0, 1.2, p_320185_ -> !((Armadillo)p_320185_).isScared()));
        this.goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(4, new AbstractSpider.SpiderAttackGoal(this));

        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new AbstractSpider.SpiderTargetGoal<>(this, Chicken.class));
        this.targetSelector.addGoal(3, new AbstractSpider.SpiderTargetGoal<>(this, Player.class));
        this.targetSelector.addGoal(4, new AbstractSpider.SpiderTargetGoal<>(this, IronGolem.class));
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        return new WallClimberNavigation(this, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLAGS_ID, (byte)0);
        builder.define(DATA_WEB_COUNT, 0);
        builder.define(DATA_ATTACK_TIME, getAttackIntervalMin());
    }


    public int getDefaultWebCount() {
        if(getRandom().nextBoolean()){
            return 1 + getRandom().nextInt(2);
        }
        return 0;
    }

    public int getAttackIntervalMin() {
        return 120;
    }

    public int getWebCount(){
        return this.entityData.get(DATA_WEB_COUNT);
    }

    public int getAttackTime(){
        return this.entityData.get(DATA_ATTACK_TIME);
    }

    public void resetAttackTime(){
        this.entityData.set(DATA_ATTACK_TIME, getAttackIntervalMin());
    }

    protected void tryDecreaseAttackTime(){
        int time = getAttackTime();
        if(time > 0){
            this.entityData.set(DATA_ATTACK_TIME, time - 1);
        }
    }

    public void tryDecreaseWebCount(){
        int count = getWebCount();
        if(count > 0){
            this.entityData.set(DATA_WEB_COUNT, count - 1);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            this.setClimbing(this.horizontalCollision);
            tryDecreaseAttackTime();
        }
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);
        entityData.set(DATA_WEB_COUNT, input.getIntOr("web_count", 0));
        input.getInt("drop_exp").ifPresentOrElse((exp)->{
            this.dropExp = exp;
        }, ()->{
            this.dropExp = getMobBaseData().dropExp();
        });
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);

        output.putInt("web_count", getWebCount());
        output.putInt("drop_exp", dropExp);
    }

    @Override
    protected int getBaseExperienceReward(@NotNull ServerLevel level) {
        return dropExp;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 0).add(Attributes.ATTACK_DAMAGE, 0).add(Attributes.MOVEMENT_SPEED, 0.3F);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SPIDER_AMBIENT;
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
        return SoundEvents.SPIDER_HURT;
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return SoundEvents.SPIDER_DEATH;
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState block) {
        this.playSound(SoundEvents.SPIDER_STEP, 0.15F, 1.0F);
    }

    @Override
    public boolean onClimbable() {
        return this.isClimbing();
    }

    @Override
    public void makeStuckInBlock(BlockState state, @NotNull Vec3 motionMultiplier) {
        if (!state.is(Blocks.COBWEB)) {
            super.makeStuckInBlock(state, motionMultiplier);
        }
    }

    @Override
    protected void dropFromLootTable(@NotNull ServerLevel level, @NotNull DamageSource damageSource, boolean playerKill) {

        if(getWebCount() > 0){
            spawnAtLocation(level, new ItemStack(Items.STRING, getWebCount()));
        }
        super.dropFromLootTable(level, damageSource, playerKill);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance potionEffect) {
        return potionEffect.is(MobEffects.POISON) ? false : super.canBeAffected(potionEffect);
    }

    public boolean isClimbing() {
        return (this.entityData.get(DATA_FLAGS_ID) & 1) != 0;
    }

    /**
     * Updates the WatchableObject (Byte) created in entityInit(), setting it to 0x01 if par1 is true or 0x00 if it is false.
     */
    public void setClimbing(boolean climbing) {
        byte b0 = this.entityData.get(DATA_FLAGS_ID);
        if (climbing) {
            b0 = (byte)(b0 | 1);
        } else {
            b0 = (byte)(b0 & -2);
        }

        this.entityData.set(DATA_FLAGS_ID, b0);
    }

    public void performRangedAttack(LivingEntity target) {

        ThrownCobweb thrownCobweb = new ThrownCobweb(level(), this, Items.COBWEB.getDefaultInstance());

        double dx = target.getX() - this.getX();
        double dy = target.getEyeY() - 1.3 - thrownCobweb.getY();
        double dz = target.getZ() - this.getZ();
        double distance = Math.sqrt(dx * dx + dz * dz);

        Vec3 oldTargetPos = webAttackGoal.getOldTargetPos();

        if(oldTargetPos != null){
            double flyTime = distance/(1.6F);

            dx += (target.getX()-oldTargetPos.x)*flyTime;
            dz += (target.getZ()-oldTargetPos.z)*flyTime;

        }

        if (this.level() instanceof ServerLevel serverlevel) {
            Projectile.spawnProjectileUsingShoot(
                    thrownCobweb, serverlevel, Items.COBWEB.getDefaultInstance(), dx, dy + distance * 0.2F, dz, 1.6F, 0
            );

        }

        this.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
    }

    public MobBaseData<AbstractSpider> getMobBaseData(){
        if(!Utils.isHardDifficulty(level())){
            return new MobBaseData<>(12,4,5);
        }

        if(Utils.isDimensionUnderground(level())){
            return new MobBaseData<>(25,8,25);
        }

        if(Utils.isOnSurface(this)){
            return new MobBaseData<>(12,4,15);
        }

        return new MobBaseData<>(15,6,15);
    }

    public void setTrueDamageChecker(BiFunction<Entity, AtomicDouble, Boolean> trueDamageChecker) {
        this.trueDamageChecker = trueDamageChecker;
    }

    public void setPoisoningDuration(int poisoningDuration) {
        this.poisoningDuration = poisoningDuration;
    }

    @Override
    public boolean doHurtTarget(@NotNull ServerLevel level, @NotNull Entity source) {

        float damage = (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        ItemStack itemstack = this.getWeaponItem();
        DamageSource damageSource = Optional.ofNullable(itemstack.getItem().getDamageSource(this)).orElseGet(
                ()-> this.damageSources().mobAttack(this)

        );
        damage = EnchantmentHelper.modifyDamage(level, itemstack, source, damageSource, damage);
        damage += itemstack.getItem().getAttackDamageBonus(source, damage, damageSource);

        if(trueDamageChecker != null){
            var damageRef = new AtomicDouble(damage);
            if(trueDamageChecker.apply(source, damageRef)){
                damageSource = this.damageSources().source(DamageTypes.INDIRECT_MAGIC, this);
            }
            damage = damageRef.floatValue();
        }

        boolean hurtSuccess = source.hurtServer(level, damageSource, damage);
        if (hurtSuccess) {
            float knockbackStrength = this.getKnockback(source, damageSource);
            if (knockbackStrength > 0.0F && source instanceof LivingEntity livingentity) {
                livingentity.knockback(knockbackStrength * 0.5F, Mth.sin(this.getYRot() * (float) (Math.PI / 180.0)), -Mth.cos(this.getYRot() * (float) (Math.PI / 180.0)));
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.6, 1.0, 0.6));
            }

            if (source instanceof LivingEntity targetLiving) {
                itemstack.hurtEnemy(targetLiving, this);

                if(poisoningDuration > 0){
                    targetLiving.addEffect(new MobEffectInstance(MobEffects.POISON, poisoningDuration), this);
                }

            }

            EnchantmentHelper.doPostAttackEffects(level, source, damageSource);
            this.setLastHurtMob(source);
            this.playAttackSound();
        }

        return hurtSuccess;

    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(
            @NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData
    ) {
        spawnGroupData = super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
        RandomSource randomsource = level.getRandom();
        if (randomsource.nextInt(100) == 0) {
            Skeleton skeleton = EntityType.SKELETON.create(this.level(), EntitySpawnReason.JOCKEY);
            if (skeleton != null) {
                skeleton.snapTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
                skeleton.finalizeSpawn(level, difficulty, spawnReason, null);
                skeleton.startRiding(this);
            }
        }

        if (spawnGroupData == null) {
            spawnGroupData = new AbstractSpider.SpiderEffectsGroupData();
            if (level.getDifficulty() == Difficulty.HARD && randomsource.nextFloat() < SPIDER_SPECIAL_EFFECT_CHANCE * difficulty.getSpecialMultiplier()) {
                ((AbstractSpider.SpiderEffectsGroupData)spawnGroupData).setRandomEffect(randomsource);
            }
        }

        if (spawnGroupData instanceof AbstractSpider.SpiderEffectsGroupData spider$spidereffectsgroupdata) {
            Holder<MobEffect> holder = spider$spidereffectsgroupdata.effect;
            if (holder != null) {
                this.addEffect(new MobEffectInstance(holder, -1));
            }
        }

        this.entityData.set(DATA_WEB_COUNT, getDefaultWebCount());

        getMobBaseData().apply(this);


        //MiteBreakAll.LOGGER.info("web count={}",getWebCount());

        return spawnGroupData;
    }

    @Override
    public @NotNull Vec3 getVehicleAttachmentPoint(Entity entity) {
        return entity.getBbWidth() <= this.getBbWidth() ? new Vec3(0.0, 0.3125 * this.getScale(), 0.0) : super.getVehicleAttachmentPoint(entity);
    }

    public void setDropExp(int dropExp) {
        this.dropExp = dropExp;
    }

    static class SpiderAttackGoal extends MeleeAttackGoal {
        public SpiderAttackGoal(AbstractSpider spider) {
            super(spider, 1.0, true);
        }

        @Override
        public boolean canUse() {
            return super.canUse() && !this.mob.isVehicle();
        }

        @Override
        public boolean canContinueToUse() {
            float f = this.mob.getLightLevelDependentMagicValue();
            if (f >= 0.5F && this.mob.getRandom().nextInt(100) == 0) {
                this.mob.setTarget(null);
                return false;
            } else {
                return super.canContinueToUse();
            }
        }
    }

    public static class SpiderEffectsGroupData implements SpawnGroupData {
        @Nullable
        public Holder<MobEffect> effect;

        public void setRandomEffect(RandomSource random) {
            int i = random.nextInt(5);
            if (i <= 1) {
                this.effect = MobEffects.SPEED;
            } else if (i <= 2) {
                this.effect = MobEffects.STRENGTH;
            } else if (i <= 3) {
                this.effect = MobEffects.REGENERATION;
            } else if (i <= 4) {
                this.effect = MobEffects.INVISIBILITY;
            }
        }
    }

    static class SpiderTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
        public SpiderTargetGoal(AbstractSpider spider, Class<T> entityTypeToTarget) {
            super(spider, entityTypeToTarget, true);
        }

        @Override
        public boolean canUse() {
            float magicValue = this.mob.getLightLevelDependentMagicValue();
            return (magicValue < 0.5F || mob.getHealth() < mob.getMaxHealth()) && super.canUse();
        }
    }
}
