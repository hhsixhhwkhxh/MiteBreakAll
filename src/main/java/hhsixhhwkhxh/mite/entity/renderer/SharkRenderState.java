package hhsixhhwkhxh.mite.entity.renderer;

import hhsixhhwkhxh.mite.MiteBreakAll;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.AnimationState;

public class SharkRenderState extends LivingEntityRenderState {

    public static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(MiteBreakAll.MOD_ID,"textures/entity/shark.png");

    public final AnimationState swimAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
}
