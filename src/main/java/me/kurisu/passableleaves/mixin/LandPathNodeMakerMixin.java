package me.kurisu.passableleaves.mixin;

import me.kurisu.passableleaves.PassableLeaves;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LandPathNodeMaker.class)
public class LandPathNodeMakerMixin {

    @Inject(method = "getCommonNodeType", at = @At("RETURN"), cancellable = true)
    private static void passableLeaves_adjustNodeType_changeLeavesToOpen(BlockView world, BlockPos pos, CallbackInfoReturnable<PathNodeType> cir) {
        if (cir.getReturnValue() == PathNodeType.LEAVES && !PassableLeaves.CONFIG.playerOnly()) {
            cir.setReturnValue(PathNodeType.OPEN);
        }
    }
}
