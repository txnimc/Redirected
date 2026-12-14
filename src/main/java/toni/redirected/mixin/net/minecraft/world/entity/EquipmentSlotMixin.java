package toni.redirected.mixin.net.minecraft.world.entity;

//? if <26.1 {
/*import toni.redirected.utils.map.CommonMaps;
import net.minecraft.world.entity.EquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
//? if <1.21 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
//?}

@Mixin(EquipmentSlot.class)
public abstract class EquipmentSlotMixin {

    @Overwrite
    public static EquipmentSlot byName(String targetName) {
        EquipmentSlot found = CommonMaps.EQUIPMENT_SLOT_NAME_MAP.get(targetName);
        // other mods catch this exception, like the original method throws
        if (found == null) throw new IllegalArgumentException("Invalid slot '" + targetName + "'");
        return found;
    }

    //? if <1.21 {
    @Redirect(method = "byTypeAndIndex", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EquipmentSlot;values()[Lnet/minecraft/world/entity/EquipmentSlot;"))
    private static EquipmentSlot[] redirectEquipmentSlots() {
        return CommonValues.EQUIPMENT_SLOTS;
    }
    //?}
}
*///?}
