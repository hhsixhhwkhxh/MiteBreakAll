package hhsixhhwkhxh.mite.entity;

import hhsixhhwkhxh.mite.entity.variant.SpiderVariant;
import hhsixhhwkhxh.mite.entity.variant.ZombieVariant;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;

public class BiomeSpider extends AbstractSpider {

    private static final EntityDataAccessor<Integer> DATA_VARIANT_ID = SynchedEntityData.defineId(BiomeSpider.class, EntityDataSerializers.INT);


    public BiomeSpider(EntityType<? extends AbstractSpider> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_VARIANT_ID, 0);
    }

    @Override
    public int getDefaultWebCount() {
        if(getRandom().nextBoolean()){
            return 1 + getRandom().nextInt(2);
        }
        return 0;
    }

    @Override
    public int getAttackIntervalMin() {
        return 120;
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

    public void setVariant(SpiderVariant variant) {
        this.entityData.set(DATA_VARIANT_ID, variant.ordinal());
    }

    public SpiderVariant getVariant() {
        return SpiderVariant.values()[this.entityData.get(DATA_VARIANT_ID)];
    }


}
