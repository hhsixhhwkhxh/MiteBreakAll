package hhsixhhwkhxh.jade;

import hhsixhhwkhxh.mite.entity.AbstractSpider;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.StreamServerDataProvider;

public class WebCountDataProvider implements StreamServerDataProvider<EntityAccessor, Integer> {

    public static final WebCountDataProvider INSTANCE = new WebCountDataProvider();

    @Override
    public @Nullable Integer streamData(EntityAccessor entityAccessor) {
        return ((AbstractSpider)entityAccessor.getEntity()).getWebCount();
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Integer> streamCodec() {
        return ByteBufCodecs.INT.cast();
    }

    @Override
    public ResourceLocation getUid() {
        return MitePlugin.UID;
    }
}
