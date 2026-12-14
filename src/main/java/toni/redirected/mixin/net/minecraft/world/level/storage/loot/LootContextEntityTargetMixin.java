package toni.redirected.mixin.net.minecraft.world.level.storage.loot;

//? if <26.1 {
/*import toni.redirected.utils.map.CommonMaps;
import net.minecraft.world.level.storage.loot.LootContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(LootContext.EntityTarget.class)
public abstract class LootContextEntityTargetMixin {
    
    @Overwrite
    public static LootContext.EntityTarget getByName(String name) {
        LootContext.EntityTarget found = CommonMaps.ENTITY_TARGET_NAME_MAP.get(name);
        // other mods catch this exception, like the original method throws
        if (found == null) throw new IllegalArgumentException("Invalid entity target " + name);
        return found;
    }
}
*///?}
