package toni.redirected.mixin.net.minecraft.world.entity.animal.horse;

//? if >=26.1 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.animal.equine.Horse.class)
public abstract class HorseMixin {
    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/equine/Markings;values()[Lnet/minecraft/world/entity/animal/equine/Markings;"))
    private net.minecraft.world.entity.animal.equine.Markings[] redirectMarkings() {
        return CommonValues.MARKINGS;
    }

    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/equine/Variant;values()[Lnet/minecraft/world/entity/animal/equine/Variant;"))
    private net.minecraft.world.entity.animal.equine.Variant[] redirectVariants() {
        return CommonValues.HORSE_VARIANTS;
    }
}
//?}
//? if >=1.21 <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.animal.horse.Horse.class)
public abstract class HorseMixin {
    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/Markings;values()[Lnet/minecraft/world/entity/animal/horse/Markings;"))
    private net.minecraft.world.entity.animal.horse.Markings[] redirectMarkings() {
        return CommonValues.MARKINGS;
    }

    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/Variant;values()[Lnet/minecraft/world/entity/animal/horse/Variant;"))
    private net.minecraft.world.entity.animal.horse.Variant[] redirectVariants() {
        return CommonValues.HORSE_VARIANTS;
    }
}
*///?}
//? if <1.21 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.animal.horse.Horse.class)
public abstract class HorseMixin {
    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/Markings;values()[Lnet/minecraft/world/entity/animal/horse/Markings;"))
    private net.minecraft.world.entity.animal.horse.Markings[] redirectMarkings() {
        return CommonValues.MARKINGS;
    }

    @Redirect(method = {"finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/world/entity/SpawnGroupData;", "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/AgeableMob;"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/horse/Variant;values()[Lnet/minecraft/world/entity/animal/horse/Variant;"))
    private net.minecraft.world.entity.animal.horse.Variant[] redirectVariants() {
        return CommonValues.HORSE_VARIANTS;
    }
}
*///?}
