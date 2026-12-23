package hhsixhhwkhxh.jade;

import hhsixhhwkhxh.mite.MiteBreakAll;
import hhsixhhwkhxh.mite.entity.AbstractSpider;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class MitePlugin implements IWailaPlugin {
    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "jade_plugin");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerEntityDataProvider(
                WebCountDataProvider.INSTANCE,
                AbstractSpider.class
        );
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerEntityComponent(
                SpiderComponentProvider.INSTANCE,
                AbstractSpider.class
        );
    }
}
