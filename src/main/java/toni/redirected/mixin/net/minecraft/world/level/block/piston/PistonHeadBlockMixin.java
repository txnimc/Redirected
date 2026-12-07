package toni.redirected.mixin.net.minecraft.world.level.block.piston;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(PistonHeadBlock.class)
public abstract class PistonHeadBlockMixin {
    @Shadow
    private static VoxelShape calculateShape(Direction direction, boolean shortArm) {
        throw new RuntimeException();
    }

@Overwrite
    private static VoxelShape [] makeShapes(boolean extended) {
        VoxelShape[] voxelShapes = new VoxelShape[CommonValues.directionsLength];
        for (Direction direction : CommonValues.DIRECTIONS) voxelShapes[direction.ordinal()] = calculateShape(direction, extended);
        return voxelShapes;
    }
}
*///?}
