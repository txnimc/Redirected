package toni.redirected.mixin.net.minecraft.world.level.block.state.properties;

//? if <26.1 {
/*import toni.redirected.utils.Utils;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.function.Predicate;

@Mixin(DirectionProperty.class)
public abstract class DirectionPropertyMixin {
    
    @Overwrite
    public static DirectionProperty create(String name, Predicate<Direction> filter) {
        return Utils.create(name, filter);
    }

}
*///?}
