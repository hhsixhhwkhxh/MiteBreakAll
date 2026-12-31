package hhsixhhwkhxh.jade;

import hhsixhhwkhxh.mite.entity.entities.monster.spider.AbstractSpider;
import hhsixhhwkhxh.mite.entity.entities.monster.spider.PhaseSpider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.Element;
import snownee.jade.api.ui.JadeUI;

public class SpiderComponentProvider implements IEntityComponentProvider {
    public static final SpiderComponentProvider INSTANCE = new SpiderComponentProvider();

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        var entity = entityAccessor.getEntity();
        if(entity instanceof PhaseSpider phaseSpider){
            Element icon = JadeUI.smallItem(new ItemStack(Items.ENDER_PEARL));
            iTooltip.add(icon);

            iTooltip.append(
                    Component.translatable("entity.mite_break_all.phase_spider.dodge_charge", phaseSpider.getDodgeCharge(), phaseSpider.getMaxDodgeCharge())
            );
            return;
        }
        if(entity instanceof AbstractSpider abstractSpider){
            Element icon = JadeUI.smallItem(new ItemStack(Items.COBWEB));
            iTooltip.add(icon);
            int webCount = abstractSpider.getWebCount();

            iTooltip.append(
                    Component.translatable("entity.mite_break_all.abstract_spider.web_count", webCount)
            );
        }
    }

    @Override
    public ResourceLocation getUid() {
        return MitePlugin.UID;
    }
}
