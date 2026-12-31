package hhsixhhwkhxh.mite.entity.goal;

import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.entity.entities.monster.zombie.BiomeZombie;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import net.minecraft.world.entity.ai.util.GoalUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

public class BreakBlockGoal extends DoorInteractGoal {
    private static final int DEFAULT_DOOR_BREAK_TIME = 240;
    protected int breakTime;
    protected int lastBreakProgress = -1;
    protected int doorBreakTime = -1;
    protected final List<BlockPos> doorPosList = new ArrayList<>(2);

    public BreakBlockGoal(Mob mob) {
        super(mob);
    }

    public BreakBlockGoal(Mob mob, int doorBreakTime) {
        this(mob);
        this.doorBreakTime = doorBreakTime;
    }

    protected int getDoorBreakTime() {
        return Math.max(DEFAULT_DOOR_BREAK_TIME, this.doorBreakTime);
    }

    @Override
    public boolean canUse() {
        if (!GoalUtils.hasGroundPathNavigation(this.mob)) {
            return false;
        }
        else if (!this.mob.horizontalCollision) {
            return false;
        }
        else {
            Path path = this.mob.getNavigation().getPath();
            LivingEntity targetEntity = mob.getTarget();
            if(targetEntity == null){
                return false;
            }
            if (path != null && !path.isDone()) {
                for (int i = 0; i < Math.min(path.getNextNodeIndex() + 2, path.getNodeCount()); i++) {
                    Node node = path.getNode(i);
                    doorPosList.clear();
                    doorPosList.add(new BlockPos(node.x, node.y, node.z));
                    doorPosList.add(new BlockPos(node.x, node.y+1, node.z));

                    for (BlockPos pos : doorPosList) {
                        this.doorPos = pos;
                        if (!(this.mob.distanceToSqr(this.doorPos.getX(), this.mob.getY(), this.doorPos.getZ()) > 2.25)) {

                            this.hasDoor = isMineable(mob, this.doorPos);
                            if (this.hasDoor) {
                                return true;
                            }
                        }
                    }

                }

                this.doorPos = this.mob.blockPosition().above();
                this.hasDoor = isMineable(mob, this.doorPos);
                return this.hasDoor;
            } else {
                return false;
            }
        }
    }

    @Override
    public void start() {
        super.start();
        this.breakTime = 0;
    }

    @Override
    public boolean canContinueToUse() {
        return this.breakTime <= this.getDoorBreakTime()
            && this.doorPos.closerToCenterThan(this.mob.position(), 2.0);
    }

    @Override
    public void stop() {
        super.stop();
        this.mob.level().destroyBlockProgress(this.mob.getId(), this.doorPos, -1);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.mob.getRandom().nextInt(20) == 0) {
            this.mob.level().levelEvent(1019, this.doorPos, 0);
            if (!this.mob.swinging) {
                this.mob.swing(this.mob.getUsedItemHand());
            }
        }

        this.breakTime++;
        int i = (int)((float)this.breakTime / this.getDoorBreakTime() * 10.0F);
        if (i != this.lastBreakProgress) {
            this.mob.level().destroyBlockProgress(this.mob.getId(), this.doorPos, i);
            this.lastBreakProgress = i;
        }

        if (this.breakTime == this.getDoorBreakTime()) {
            this.mob.level().removeBlock(this.doorPos, false);
            this.mob.level().levelEvent(1021, this.doorPos, 0);
            this.mob.level().levelEvent(2001, this.doorPos, Block.getId(this.mob.level().getBlockState(this.doorPos)));
        }
    }



    private boolean isMineable(Mob mob, BlockPos blockPos) {

        if(mob == null || blockPos == null || mob.level().isClientSide()){
            return false;
        }

        BlockState blockState = this.mob.level().getBlockState(blockPos);

        if(blockState.isAir()){
            return false;
        }

        Holder<Biome> biomeHolder = this.mob.level().getBiome(blockPos);

        if(Utils.isHardDifficulty(this.mob.level())){
            ItemStack mainHandItemStack = mob.getMainHandItem();

            boolean isMountain = biomeHolder.is(BiomeTags.IS_MOUNTAIN);
            boolean isHill = biomeHolder.is(BiomeTags.IS_HILL);
            boolean isJungle = biomeHolder.is(BiomeTags.IS_JUNGLE);

            boolean isStone = blockState.is(Tags.Blocks.STONES);
            boolean isZombieVariant = (mob instanceof BiomeZombie);

            if(mainHandItemStack.isEmpty() && isStone && !isZombieVariant && !isMountain && !isHill && !isJungle){
                return false;
            }

            boolean isDirtOrGrass = blockState.is(Blocks.GRASS_BLOCK) || blockState.is(Blocks.DIRT);

            if((isDirtOrGrass || isStone) && !isZombieVariant && biomeHolder.value().getBaseTemperature() < 0.1){
                return false;
            }
        }

        float destroySpeed = blockState.getDestroySpeed(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);

        return Utils.isLegacySolid(blockState, this.mob.level(), blockPos) && destroySpeed >= 0;

    }

    public double distanceToSqr(double x1, double z1, double x2, double z2) {
        double d0 = x2 - x1;
        double d2 = z2 - z1;
        return Mth.sqrt((float) (d0 * d0 + d2 * d2));
    }
}
