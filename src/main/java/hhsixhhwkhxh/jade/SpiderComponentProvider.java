package hhsixhhwkhxh.jade;

import hhsixhhwkhxh.mite.entity.AbstractSpider;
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

import java.util.Optional;

public class SpiderComponentProvider implements IEntityComponentProvider {
    public static final SpiderComponentProvider INSTANCE = new SpiderComponentProvider();

    @Override
    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        var entity = entityAccessor.getEntity();
        if(entity instanceof AbstractSpider){
            Optional<Integer> webCountOpt = WebCountDataProvider.INSTANCE.decodeFromData(entityAccessor);

            if(webCountOpt.isEmpty()){
                return;
            }
            Element icon = JadeUI.smallItem(new ItemStack(Items.COBWEB));
            iTooltip.add(icon);
            int webCount = webCountOpt.get();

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
