package hhsixhhwkhxh.mite.entity.state;

import hhsixhhwkhxh.mite.MiteBreakAll;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.AnimationState;

//@OnlyIn(Dist.CLIENT)
public class ElephantRenderState extends LivingEntityRenderState {
    private static final ResourceLocation DEFAULT_TEXTURE = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID,"textures/entity/elephant_asian.png");
    public boolean isAngry;
    public ResourceLocation texture = DEFAULT_TEXTURE;

    public final AnimationState earFlapAnimationState = new AnimationState();
    public final AnimationState tailFlickAnimationState = new AnimationState();
    public final AnimationState trunkCurlAnimationState = new AnimationState();
}
