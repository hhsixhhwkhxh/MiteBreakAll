package hhsixhhwkhxh.mite.entity;

import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.PlayerTeam;
import org.jetbrains.annotations.NotNull;

public class SplittingCreeper extends AbstractCreeper {

    public SplittingCreeper(EntityType<? extends AbstractCreeper> entityType, Level level) {
        super(entityType, level);

    }

    @Override
    public void remove(Entity.@NotNull RemovalReason reason) {
        if (!this.level().isClientSide && this.isDeadOrDying()) {

            int childCount = 2 + this.random.nextInt(3);
            PlayerTeam playerteam = this.getTeam();
            var target = getTarget();

            this.preventConversionSpawns = true;
            for (int index = 0; index < childCount; index++) {
                float offsetX = (index % 2 - 0.5F) * 2F;
                float offsetZ = (index / 2 - 0.5F) * 2F;
                SmallCreeper smallCreeper = this.convertTo(
                        ModEntityTypes.SMALL_CREEPER.get(), new ConversionParams(ConversionType.SPLIT_ON_DEATH, false, false, playerteam), EntitySpawnReason.TRIGGERED, creeper -> {
                            creeper.snapTo(this.getX() + offsetX, this.getY() + 0.5, this.getZ() + offsetZ, this.random.nextFloat() * 360.0F, 0.0F);
                        }
                );
                if (smallCreeper != null) {

                    if(target != null){
                        smallCreeper.setTarget(target);
                    }
                    this.level().addFreshEntity(smallCreeper);
                }
            }
            this.preventConversionSpawns = false;

        }

        super.remove(reason);
    }

}
