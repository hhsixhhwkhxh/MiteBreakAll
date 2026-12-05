package hhsixhhwkhxh.mite.mixin;

import net.minecraft.world.level.pathfinder.PathType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
* 给PathType新增一个枚举类型
*/

@Mixin(PathType.class)
public abstract class PathTypeMixin {
    @Unique
    private static PathType MINEABLE_BLOCK;

    @Inject(method = "$values", at = @At("TAIL"), cancellable = true)
    private static void values(CallbackInfoReturnable<PathType[]> cir){
        PathType[] originArray = cir.getReturnValue();
        PathType[] modifiedArray = new PathType[originArray.length + 1];
        System.arraycopy(originArray,0, modifiedArray, 0, originArray.length);
        MINEABLE_BLOCK = init("MINEABLE_BLOCK", originArray.length, -1);
        modifiedArray[originArray.length] = MINEABLE_BLOCK;
        cir.setReturnValue(modifiedArray);
    }

    @Invoker("<init>")
    static PathType init(String name, int ordinal, float malus){
        throw new AssertionError();
    }
}
