package hhsixhhwkhxh.mite.custom;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.entities.IEnvironmentScaledMob;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Objects;

public record MobBaseData<T extends LivingEntity & IEnvironmentScaledMob<T>>(double maxHealth, double attackDamage, int dropExp){
    static ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "mite_mob_base");

    public void apply(T mob){
        Objects.requireNonNull(mob.getAttribute(Attributes.MAX_HEALTH)).addPermanentModifier(
                new AttributeModifier(id, maxHealth, AttributeModifier.Operation.ADD_VALUE)
        );
        mob.setHealth((float) maxHealth);

        Objects.requireNonNull(mob.getAttribute(Attributes.ATTACK_DAMAGE)).addPermanentModifier(
                new AttributeModifier(id, attackDamage, AttributeModifier.Operation.ADD_VALUE)
        );

        mob.setDropExp(dropExp);
    }
}
