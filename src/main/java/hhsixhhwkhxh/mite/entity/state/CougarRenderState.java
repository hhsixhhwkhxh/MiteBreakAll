package hhsixhhwkhxh.mite.entity.state;

import hhsixhhwkhxh.mite.MiteBreakAll;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;

//@OnlyIn(Dist.CLIENT)
public class CougarRenderState extends LivingEntityRenderState {
    public static final ResourceLocation DEFAULT_TEXTURE = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID,"textures/entity/cougar.png");
    public boolean isAngry;

}
