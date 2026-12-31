package hhsixhhwkhxh.mite.entity.entities.monster.spider;

import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.MobBaseData;
import hhsixhhwkhxh.mite.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PhaseSpider extends WoodSpider{

    private static final EntityDataAccessor<Integer> DATA_DODGE_CHARGE = SynchedEntityData.defineId(PhaseSpider.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_MAX_DODGE_CHARGE = SynchedEntityData.defineId(PhaseSpider.class, EntityDataSerializers.INT);

    private int maxDodgeCooldownTicks = 40;
    private int dodgeCooldownTicks = 0;

    public PhaseSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public MobBaseData<AbstractSpider> getMobBaseData() {
        if(!Utils.isHardDifficulty(level())){
            return new MobBaseData<>(20, 3, 10);
        }
        if(Utils.isDimensionUnderground(level())){
            return new MobBaseData<>(40, 6, 40);
        }
        if(Utils.isOnSurface(this)){
            return new MobBaseData<>(20, 3, 20);
        }
        return new MobBaseData<>(30, 5, 30);
    }

    @Override
    public int getDefaultWebCount() {
        return 0;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_DODGE_CHARGE, 0);
        builder.define(DATA_MAX_DODGE_CHARGE, 0);
    }

    @Override
    public boolean hurtServer(@NotNull ServerLevel level, @NotNull DamageSource damageSource, float amount) {

        var entity = damageSource.getEntity();
        if(dodgeCooldownTicks > 0 || getDodgeCharge() <= 0 ||
                (entity instanceof LivingEntity livingEntity && livingEntity.getMainHandItem().is(ModItems.ANCIENT_METAL_SWORD))||
                damageSource.is(DamageTypes.ON_FIRE) || damageSource.is(DamageTypes.FALL) || damageSource.is(DamageTypes.MAGIC) ||
                (entity != null && getY() - entity.getY() > 2)
        ){
            return super.hurtServer(level, damageSource, amount);
        }

        if(randomTeleports()){
            dodgeCooldownTicks = maxDodgeCooldownTicks;
            entityData.set(DATA_DODGE_CHARGE, getDodgeCharge() - 1);
            return false;
        }

        return super.hurtServer(level, damageSource, amount);
    }

    @Override
    public void tick() {
        super.tick();

        if(level().isClientSide){
            return;
        }

        if(dodgeCooldownTicks > 0){
            dodgeCooldownTicks--;
        }

        long tick = level().getGameTime();
        if(getDodgeCharge() < getMaxDodgeCharge() && tick % 100 == 0){
            entityData.set(DATA_DODGE_CHARGE, getDodgeCharge() + 1);
        }

        Path path = getNavigation().getPath();

        if(path != null && !path.isDone() && tick % 10 == 0 && getRandom().nextInt(3) == 0){
            int nodeCount = path.getNodeCount() - path.getNextNodeIndex();
            if(nodeCount > 1){
                int stepOver = Mth.clamp(getRandom().nextInt(nodeCount), 1, 4);
                path.setNextNodeIndex(path.getNextNodeIndex() + stepOver);

                Node node = path.getNextNode();

                if(distanceToSqr(node.x, node.y, node.z) > 3){
                    teleport(node.x, node.y, node.z);
                }

            }
        }
    }

    public int getDodgeCharge(){
        return entityData.get(DATA_DODGE_CHARGE);
    }

    public int getMaxDodgeCharge(){
        return entityData.get(DATA_MAX_DODGE_CHARGE);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData) {
        int dodgeCharge = 2 + getRandom().nextInt(3);
        entityData.set(DATA_DODGE_CHARGE, dodgeCharge);
        entityData.set(DATA_MAX_DODGE_CHARGE, dodgeCharge);
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
    }

    protected boolean randomTeleports() {
        for (int i = 0; i < 64; i++) {
            if(randomTeleport()){
                return true;
            }
        }
        return false;
    }

    protected boolean randomTeleport() {
        if (!this.level().isClientSide() && this.isAlive()) {
            double d0 = this.getX() + (this.random.nextDouble() - 0.5) * 10.0;
            double d1 = this.getY() + (this.random.nextInt(8) - 4);
            double d2 = this.getZ() + (this.random.nextDouble() - 0.5) * 10.0;
            return this.teleport(d0, d1, d2);
        } else {
            return false;
        }
    }

    private boolean teleport(double x, double y, double z) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos(x, y, z);

        while (blockpos$mutableblockpos.getY() > this.level().getMinY() && !this.level().getBlockState(blockpos$mutableblockpos).blocksMotion()) {
            blockpos$mutableblockpos.move(Direction.DOWN);
        }

        BlockState blockstate = this.level().getBlockState(blockpos$mutableblockpos);
        boolean blocksMotion = blockstate.blocksMotion();
        boolean isWater = blockstate.getFluidState().is(FluidTags.WATER);
        if (blocksMotion && !isWater) {
            Vec3 vec3 = this.position();
            boolean tpSuccess = this.randomTeleport(x, y, z, true);
            if (tpSuccess) {
                this.level().gameEvent(GameEvent.TELEPORT, vec3, GameEvent.Context.of(this));
                if (!this.isSilent()) {
                    this.level().playSound(null, this.xo, this.yo, this.zo, SoundEvents.ENDERMAN_TELEPORT, this.getSoundSource(), 1.0F, 1.0F);
                    this.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                }
            }

            return tpSuccess;
        } else {
            return false;
        }
    }

    @Override
    public float getLightLevelDependentMagicValue() {
        return 0;
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);

        entityData.set(DATA_DODGE_CHARGE, input.getIntOr("dodge_charge", 0));
        entityData.set(DATA_MAX_DODGE_CHARGE, input.getIntOr("max_dodge_charge", 0));

        dodgeCooldownTicks = input.getIntOr("dodge_cooldown_ticks", 0);
        maxDodgeCooldownTicks = input.getIntOr("max_dodge_cooldown_ticks", 40);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);

        output.putInt("dodge_charge", getDodgeCharge());
        output.putInt("max_dodge_charge", getMaxDodgeCharge());

        output.putInt("dodge_cooldown_ticks", dodgeCooldownTicks);
        output.putInt("max_dodge_cooldown_ticks", maxDodgeCooldownTicks);
    }
}
