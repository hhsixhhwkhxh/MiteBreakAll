package hhsixhhwkhxh.mite.entity.goal;

import hhsixhhwkhxh.mite.entity.AbstractSpider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class RangedWebAttackGoal<T extends AbstractSpider> extends Goal {
    private final T mob;
    private final double speedModifier;
    private final float attackRadiusSqr;
    private int seeTime;
    private boolean strafingClockwise;
    private boolean strafingBackwards;
    private int strafingTime = -1;



    private Vec3 oldTargetPos;


//    public <M extends Monster> RangedWebAttackGoal(M mob, double speedModifier, int attackIntervalMin, float attackRadius) {
//        this((T) mob, speedModifier, attackIntervalMin, attackRadius);
//    }

    public RangedWebAttackGoal(T mob, double speedModifier, float attackRadiusSqr) {
        this.mob = mob;
        this.speedModifier = speedModifier;
        this.attackRadiusSqr = attackRadiusSqr * attackRadiusSqr;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }


    @Override
    public boolean canUse() {
        return this.mob.getTarget() != null && this.mob.getWebCount() > 0 && this.mob.getAttackTime() <= 0;
    }

    @Override
    public boolean canContinueToUse() {
        return (this.canUse() || !this.mob.getNavigation().isDone()) && this.mob.getAttackTime() <= 0 && this.mob.getWebCount() > 0;
    }

    @Override
    public void start() {
        super.start();
        //this.mob.setAggressive(true);
    }

    @Override
    public void stop() {
        super.stop();
        //this.mob.setAggressive(false);
        this.seeTime = 0;
        //this.mob.stopUsingItem();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity livingEntity = this.mob.getTarget();
        if (livingEntity == null) {
            return;
        }


        double distance = this.mob.distanceToSqr(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
        boolean hasLineOfSight = this.mob.getSensing().hasLineOfSight(livingEntity);
        boolean hasSeeTime = this.seeTime > 0;
        if (hasLineOfSight != hasSeeTime) {
            this.seeTime = 0;
        }

        if (hasLineOfSight) {
            this.seeTime++;
        } else {
            this.seeTime--;
        }

        if (distance <= this.attackRadiusSqr && this.seeTime >= 20) {
            this.mob.getNavigation().stop();
            this.strafingTime++;
        } else {
            this.mob.getNavigation().moveTo(livingEntity, this.speedModifier);
            this.strafingTime = -1;
        }

        if (this.strafingTime >= 20) {
            if (this.mob.getRandom().nextFloat() < 0.3) {
                this.strafingClockwise = !this.strafingClockwise;
            }

            if (this.mob.getRandom().nextFloat() < 0.3) {
                this.strafingBackwards = !this.strafingBackwards;
            }

            this.strafingTime = 0;
        }

        if (this.strafingTime > -1) {
            if (distance > this.attackRadiusSqr * 0.75F) {
                this.strafingBackwards = false;
            } else if (distance < this.attackRadiusSqr * 0.25F) {
                this.strafingBackwards = true;
            }

            this.mob.getMoveControl().strafe(this.strafingBackwards ? -0.5F : 0.5F, this.strafingClockwise ? 0.5F : -0.5F);
            if (this.mob.getControlledVehicle() instanceof Mob mob) {
                mob.lookAt(livingEntity, 30.0F, 30.0F);
            }

            this.mob.lookAt(livingEntity, 30.0F, 30.0F);
        } else {
            this.mob.getLookControl().setLookAt(livingEntity, 30.0F, 30.0F);
        }


        if(seeTime > 20){
            this.mob.performRangedAttack(mob.getTarget());
            this.mob.resetAttackTime();
            this.mob.tryDecreaseWebCount();
            stop();
        }else if (!hasLineOfSight && this.seeTime < -60) {
            stop();
        }

        oldTargetPos = this.mob.getTarget().position();

    }

    public Vec3 getOldTargetPos() {
        return oldTargetPos;
    }
}
