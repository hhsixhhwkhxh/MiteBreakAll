package hhsixhhwkhxh.mite.entity.entities.monster.zombie;

import hhsixhhwkhxh.mite.entity.goal.BreakBlockGoal;
import hhsixhhwkhxh.mite.entity.variant.ZombieVariant;
import hhsixhhwkhxh.mite.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.ZombieAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BiomeZombie extends Zombie {

    private static final EntityDataAccessor<Integer> DATA_VARIANT_ID = SynchedEntityData.defineId(BiomeZombie.class, EntityDataSerializers.INT);



    public BiomeZombie(EntityType<? extends Zombie> entityType, Level level) {
        super(entityType, level);
        this.setCanBreakDoors(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_VARIANT_ID, 0);
    }

    public void setVariant(ZombieVariant variant) {
        this.entityData.set(DATA_VARIANT_ID, variant.ordinal());
    }

    public ZombieVariant getVariant() {
        return ZombieVariant.values()[this.entityData.get(DATA_VARIANT_ID)];
    }

    @Override
    protected boolean isSunBurnTick() {
        boolean flag = super.isSunBurnTick();
        if(getVariant() != ZombieVariant.SNOW || !flag){
            return flag;
        }
        BlockPos blockpos = BlockPos.containing(this.getX(), this.getY(), this.getZ());
        Holder<Biome> biomeHolder = level().getBiome(blockpos);

        return !biomeHolder.is(Tags.Biomes.IS_COLD);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("variant_id", entityData.get(DATA_VARIANT_ID));

    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);

        input.getInt("variant_id").ifPresent(ordinal ->{
            if(ordinal < 0 || ordinal >= ZombieVariant.values().length){
                return;
            }
            this.entityData.set(DATA_VARIANT_ID, ordinal);
        });
    }

    @Override
    public void setCanBreakDoors(boolean canBreakDoors) {
        super.setCanBreakDoors(true);
    }

    @Override
    protected void addBehaviourGoals() {

        this.goalSelector.addGoal(1, new BreakBlockGoal(this));
        this.goalSelector.addGoal(2, new ZombieAttackGoal(this, 1.0, false));
        this.goalSelector.addGoal(6, new MoveThroughVillageGoal(this, 1.0, true, 4, this::canBreakDoors));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers(ZombifiedPiglin.class));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, true, false, Turtle.BABY_ON_LAND_SELECTOR));

    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        return new GroundPathNavigation(this, level);
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return switch (getVariant()){
            case PLAIN -> ModItems.PLAIN_ZOMBIE_SPAWN_EGG.toStack();
            case SNOW -> ModItems.SNOW_ZOMBIE_SPAWN_EGG.toStack();
            default -> super.getPickResult();
        };
    }
}
