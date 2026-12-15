package hhsixhhwkhxh.mite.custom;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.AbstractSpider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Objects;

public record SpiderBaseData(double maxHealth, double attackDamage, int dropExp){
    static ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "spider_base");

    public void apply(AbstractSpider spider){
        Objects.requireNonNull(spider.getAttribute(Attributes.MAX_HEALTH)).addPermanentModifier(
                new AttributeModifier(id, maxHealth, AttributeModifier.Operation.ADD_VALUE)
        );
        spider.setHealth((float) maxHealth);

        Objects.requireNonNull(spider.getAttribute(Attributes.ATTACK_DAMAGE)).addPermanentModifier(
                new AttributeModifier(id, attackDamage, AttributeModifier.Operation.ADD_VALUE)
        );

        spider.setDropExp(dropExp);
    }
}
