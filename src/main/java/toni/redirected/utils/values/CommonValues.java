package toni.redirected.utils.values;

public class CommonValues {
//? if >=1.21 {
    public static final net.minecraft.world.level.pathfinder.PathType[] BLOCK_PATH_TYPES = net.minecraft.world.level.pathfinder.PathType.values();
//?}
//? if <1.21 {
/*    public static final net.minecraft.world.level.pathfinder.BlockPathTypes[] BLOCK_PATH_TYPES = net.minecraft.world.level.pathfinder.BlockPathTypes.values();
*///?}
//? if <1.21 {
/*    public static final net.minecraft.world.level.saveddata.maps.MapDecoration.Type[] MAP_DECORATION_TYPES = net.minecraft.world.level.saveddata.maps.MapDecoration.Type.values();
*///?}
    public static final net.minecraft.server.packs.PackType[] PACK_TYPES = net.minecraft.server.packs.PackType.values();
    public static final net.minecraft.world.level.block.state.properties.Half[] HALVES = net.minecraft.world.level.block.state.properties.Half.values();
//? if <26.3 {
/*    public static final net.minecraft.core.Direction8[] DIRECTION_8_S = net.minecraft.core.Direction8.values();
*///?}
//? if <26.1 {
/*    public static final net.minecraft.world.level.levelgen.GenerationStep.Carving[] GENERATION_STEP_CARVINGS = net.minecraft.world.level.levelgen.GenerationStep.Carving.values();
*///?}
    public static final net.minecraft.core.Direction[] DIRECTIONS = net.minecraft.core.Direction.values();
    public static final net.minecraft.core.Direction.Axis[] AXES = net.minecraft.core.Direction.Axis.values();
    public static final net.minecraft.world.InteractionHand[] INTERACTION_HANDS = net.minecraft.world.InteractionHand.values();
    public static final net.minecraft.sounds.SoundSource[] SOUND_SOURCES = net.minecraft.sounds.SoundSource.values();
    public static final net.minecraft.world.level.levelgen.Heightmap.Types[] HEIGHT_MAP_TYPES = net.minecraft.world.level.levelgen.Heightmap.Types.values();
    public static final net.minecraft.world.entity.MobCategory[] MOB_CATEGORIES = net.minecraft.world.entity.MobCategory.values();
    public static final net.minecraft.world.Difficulty[] DIFFICULTIES = net.minecraft.world.Difficulty.values();
    public static final net.minecraft.world.level.block.entity.CommandBlockEntity.Mode[] COMMAND_BLOCK_ENTITY_MODES = net.minecraft.world.level.block.entity.CommandBlockEntity.Mode.values();
    public static final net.minecraft.world.level.block.entity.JigsawBlockEntity.JointType[] JOINT_TYPES = net.minecraft.world.level.block.entity.JigsawBlockEntity.JointType.values();
    public static final net.minecraft.world.level.block.Mirror[] MIRRORS = net.minecraft.world.level.block.Mirror.values();
    public static final net.minecraft.world.item.DyeColor[] DYE_COLORS = net.minecraft.world.item.DyeColor.values();
    public static final net.minecraft.world.level.GameType[] GAME_TYPES = net.minecraft.world.level.GameType.values();
//? if <26.3 {
/*    public static final net.minecraft.world.level.block.state.properties.DripstoneThickness[] DRIPSTONE_THICKNESSES = net.minecraft.world.level.block.state.properties.DripstoneThickness.values();
*///?}
    public static final net.minecraft.world.entity.EquipmentSlot[] EQUIPMENT_SLOTS = net.minecraft.world.entity.EquipmentSlot.values();
    public static final net.minecraft.world.scores.criteria.ObjectiveCriteria.RenderType[] OBJECTIVE_CRITERIA_RENDER_TYPES = net.minecraft.world.scores.criteria.ObjectiveCriteria.RenderType.values();
//? if >=26.1 {
    public static final net.minecraft.world.entity.animal.equine.Markings[] MARKINGS = net.minecraft.world.entity.animal.equine.Markings.values();
//?}
//? if <26.1 {
/*    public static final net.minecraft.world.entity.animal.horse.Markings[] MARKINGS = net.minecraft.world.entity.animal.horse.Markings.values();
*///?}
//? if >=26.1 {
    public static final net.minecraft.world.entity.animal.equine.Variant[] HORSE_VARIANTS = net.minecraft.world.entity.animal.equine.Variant.values();
//?}
//? if <26.1 {
/*    public static final net.minecraft.world.entity.animal.horse.Variant[] HORSE_VARIANTS = net.minecraft.world.entity.animal.horse.Variant.values();
*///?}
//? if >=26.1 {
    public static final net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup[] PICKUPS = net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup.values();
//?}
//? if <26.1 {
/*    public static final net.minecraft.world.entity.projectile.AbstractArrow.Pickup[] PICKUPS = net.minecraft.world.entity.projectile.AbstractArrow.Pickup.values();
*///?}
    public static final net.minecraft.world.level.block.SupportType[] SUPPORT_TYPES = net.minecraft.world.level.block.SupportType.values();
    public static final net.minecraft.world.level.block.Rotation[] ROTATIONS = net.minecraft.world.level.block.Rotation.values();
    public static final net.minecraft.world.level.levelgen.GenerationStep.Decoration[] DECORATIONS = net.minecraft.world.level.levelgen.GenerationStep.Decoration.values();
    public static final int directionsLength = DIRECTIONS.length;
//? if <26.1 {
/*    public static final net.minecraft.world.level.chunk.storage.IOWorker.Priority[] IO_WORKER_PRIORITIES = net.minecraft.world.level.chunk.storage.IOWorker.Priority.values();
    public static final net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type[] DENSITY_FUNCTIONS_MARKER_TYPES = net.minecraft.world.level.levelgen.DensityFunctions.Marker.Type.values();
    public static final net.minecraft.world.level.levelgen.DensityFunctions.Mapped.Type[] DENSITY_FUNCTIONS_MAPPED_TYPES = net.minecraft.world.level.levelgen.DensityFunctions.Mapped.Type.values();
    public static final net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type[] DENSITY_FUNCTIONS_TWO_ARGUMENT_SIMPLE_FUNCTION_TYPES = net.minecraft.world.level.levelgen.DensityFunctions.TwoArgumentSimpleFunction.Type.values();
*///?}
}
