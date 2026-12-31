package hhsixhhwkhxh.mite.entity.entities;

import hhsixhhwkhxh.mite.custom.MobBaseData;
import net.minecraft.world.entity.LivingEntity;

public interface IEnvironmentScaledMob <T extends LivingEntity & IEnvironmentScaledMob<T>>{


    void setDropExp(int dropExp);

    MobBaseData<T> getMobBaseData();


}
