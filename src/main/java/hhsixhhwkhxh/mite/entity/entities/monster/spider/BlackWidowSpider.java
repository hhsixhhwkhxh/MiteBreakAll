package hhsixhhwkhxh.mite.entity.entities.monster.spider;

import hhsixhhwkhxh.mite.Utils;
import hhsixhhwkhxh.mite.custom.MobBaseData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BlackWidowSpider extends WoodSpider{
    public BlackWidowSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public MobBaseData<AbstractSpider> getMobBaseData() {
        if(Utils.isHardDifficulty(level()) && Utils.isDimensionOverworld(level())){
            setPoisoningDuration(1200);
            return new MobBaseData<>(30, 5, 20);
        }
        setPoisoningDuration(200);
        return new MobBaseData<>(6, 1, 8);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull EntitySpawnReason spawnReason, @Nullable SpawnGroupData spawnGroupData) {
        setTrueDamageChecker((targetEntity, damage)-> (targetEntity instanceof LivingEntity targetLiving && targetLiving.hasEffect(MobEffects.POISON)));
        return super.finalizeSpawn(level, difficulty, spawnReason, spawnGroupData);
    }

    @Override
    public float getLightLevelDependentMagicValue() {
        return 0F;
    }
}
