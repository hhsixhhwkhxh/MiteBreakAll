package hhsixhhwkhxh.mite.entity.variant;

import com.mojang.serialization.Codec;
import hhsixhhwkhxh.mite.MiteBreakAll;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum SpiderVariant implements StringRepresentable {
    PLAIN("plain"),SNOW("snow");

    private final String name;
    SpiderVariant(String name){
        this.name = name;
    }

    public ResourceLocation getTextureResourceLocation(){
        return ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID, "textures/entity/spider/" + name + "_spider.png");
    }

    @Override
    public @NotNull String getSerializedName() {
        return name;
    }

    public static final Codec<SpiderVariant> CODEC = StringRepresentable.fromValues(SpiderVariant::values);

    public static final IntFunction<SpiderVariant> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final StreamCodec<ByteBuf, SpiderVariant> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Enum::ordinal);


}
