package com.smanzana.nostrumfairies.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public class Location {

	private BlockPos pos;
	private ResourceKey<Level> dimension;
	
	public Location(BlockPos pos, ResourceKey<Level> dimension) {
		this.pos = pos;
		this.dimension = dimension;
	}
	
	public Location(Level world, BlockPos pos) {
		this(pos, world.dimension());
	}
	
	public BlockPos getPos() {
		return pos;
	}
	
	public ResourceKey<Level> getDimension() {
		return dimension;
	}
	
	@Override
	public boolean equals(Object o) {
		return o instanceof Location && ((Location) o).hashCode() == hashCode();
	}
	
	@Override
	public int hashCode() {
		return pos.hashCode() + 277 * dimension.hashCode();
	}
	
	private static final String NBT_DIM = "dim";
	private static final String NBT_POS = "pos";
	
	public CompoundTag toNBT() {
		return toNBT(new CompoundTag());
	}
	
	public CompoundTag toNBT(CompoundTag tag) {
		tag.putString(NBT_DIM, dimension.location().toString());
		tag.put(NBT_POS, NbtUtils.writeBlockPos(pos));
		return tag;
	}
	
	public static Location FromNBT(CompoundTag tag) {
		return new Location(
				NbtUtils.readBlockPos(tag.getCompound(NBT_POS)),
				ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(tag.getString(NBT_DIM)))
				);
	}
	
}
