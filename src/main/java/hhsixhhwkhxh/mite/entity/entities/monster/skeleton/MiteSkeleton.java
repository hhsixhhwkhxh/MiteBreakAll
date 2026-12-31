package hhsixhhwkhxh.mite.entity.entities.monster.skeleton;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class MiteSkeleton extends AbstractMiteSkeleton{
    public MiteSkeleton(EntityType<? extends AbstractMiteSkeleton> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FOLLOW_RANGE,30.0).add(Attributes.MAX_HEALTH, 0).add(Attributes.ATTACK_DAMAGE, 0);
    }

}
