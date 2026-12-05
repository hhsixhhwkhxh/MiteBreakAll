package hhsixhhwkhxh.mite.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.logging.LogUtils;
import hhsixhhwkhxh.mite.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.neoforged.neoforge.common.Tags;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WalkNodeEvaluator.class)
public abstract class WalkNodeEvaluatorMixin extends NodeEvaluator {

    private static final Logger LOGGER = LogUtils.getLogger();

    @Inject(method = "getPathTypeFromState", at = @At("RETURN"), cancellable = true)
    private static void getPathTypeFromState(BlockGetter level, BlockPos pos, CallbackInfoReturnable<PathType> cir) {

        PathType pathType = cir.getReturnValue();

        if(pathType != PathType.BLOCKED){
            return;
        }

        if(mayMineable(level, pos)){
            cir.setReturnValue(PathType.valueOf("MINEABLE_BLOCK"));
        }
    }


    @WrapOperation(method = "findAcceptedNode", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/pathfinder/WalkNodeEvaluator;getCachedPathType(III)Lnet/minecraft/world/level/pathfinder/PathType;"))
    protected PathType findAcceptedNode(WalkNodeEvaluator instance, int x, int y, int z, Operation<PathType> original, @Local(argsOnly = true, ordinal = 3) int verticalDeltaLimit) {

        PathType pathType = original.call(instance, x, y, z);
        //PathType old = pathType;

        if(!canOpenDoors){
            return pathType;
        }

        if(pathType == PathType.valueOf("MINEABLE_BLOCK")){
            if(verticalDeltaLimit > 0 && getCachedPathType(x,y+2,z).getMalus() >= 0){
                pathType = PathType.BLOCKED;
            }else{
                pathType = PathType.WALKABLE_DOOR;
            }
        }

        //LOGGER.info("verticalDeltaLimit={} , pathType : {}->{}", verticalDeltaLimit, old, pathType);
        return pathType;
    }


    @Shadow
    protected PathType getCachedPathType(int x, int y, int z) {
        return null;
    }


    @Unique
    private static boolean mayMineable(BlockGetter level,BlockPos blockPos) {

        if(blockPos == null){
            return false;
        }

        BlockState blockState = level.getBlockState(blockPos);

        if(blockState.isAir()){
            return false;
        }

        if(blockState.is(Tags.Blocks.STONES) || blockState.is(Blocks.GRASS_BLOCK) || blockState.is(Blocks.DIRT)){
            return true;
        }

        float destroySpeed = blockState.getDestroySpeed(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);

        return Utils.isLegacySolid(blockState, level, blockPos) && destroySpeed >= 0;

    }

}
