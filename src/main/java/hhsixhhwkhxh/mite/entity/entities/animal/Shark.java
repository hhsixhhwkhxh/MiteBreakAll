package hhsixhhwkhxh.mite.entity.entities.animal;

import hhsixhhwkhxh.mite.item.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class Shark extends AbstractFish {

    public static final byte SWIM_START_ANIMATION_ID = 60;
    public static final byte SWIM_STOP_ANIMATION_ID = 61;
    public static final byte ATTACK_ANIMATION_ID = 62;

    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();

    public Shark(EntityType<? extends AbstractFish> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected SoundEvent getFlopSound() {
        return null;
    }

    @Override
    public @NotNull ItemStack getBucketItemStack() {
        return new ItemStack(ModItems.SHARK_BUCKET.get());
    }

    public static AttributeSupplier.@NotNull Builder createAttributes() {
        return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 100.0).add(Attributes.ATTACK_DAMAGE, 12.0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 6.0, true){

            @Override
            protected void checkAndPerformAttack(@NotNull LivingEntity target) {
                if(this.canPerformAttack(target)){
                    Shark.this.level().broadcastEntityEvent(Shark.this, ATTACK_ANIMATION_ID);
                }
                super.checkAndPerformAttack(target);
            }
        });
        this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 3.0, 20){
            @Override
            public boolean canUse() {
                return Shark.this.canRandomSwim() && super.canUse();
            }

            @Override
            public void start() {
                super.start();
                Shark.this.level().broadcastEntityEvent(Shark.this, SWIM_START_ANIMATION_ID);
            }

            @Override
            public void stop() {
                super.stop();
                Shark.this.level().broadcastEntityEvent(Shark.this, SWIM_STOP_ANIMATION_ID);
            }
        });



        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Turtle.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, AbstractSchoolingFish.class, true));


    }


    @Override
    public void handleEntityEvent(byte id) {
        switch (id){
            case SWIM_START_ANIMATION_ID -> swimAnimationState.start(this.tickCount);
            case SWIM_STOP_ANIMATION_ID -> swimAnimationState.stop();
            case ATTACK_ANIMATION_ID -> attackAnimationState.start(this.tickCount);
            default -> super.handleEntityEvent(id);
        }
    }
}
