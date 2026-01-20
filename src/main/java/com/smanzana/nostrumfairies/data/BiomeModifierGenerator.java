package com.smanzana.nostrumfairies.data;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.entity.FairyEntities;
import com.smanzana.nostrumfairies.tags.FairyTags;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings.SpawnerData;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers.AddSpawnsBiomeModifier;
import net.minecraftforge.registries.ForgeRegistries;

public final class BiomeModifierGenerator {
	
	private BiomeModifierGenerator() {
		
	}
	
	protected static final ResourceKey<BiomeModifier> entKey(String name) {
		return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, NostrumFairies.Loc("entity/" + name));
	}
	
	protected static final ResourceKey<BiomeModifier> featureKey(String name) {
		return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, NostrumFairies.Loc("feature/" + name));
	}
	
	public static final void Bootstrap(BootstapContext<BiomeModifier> bootstrap) {
		HolderGetter<Biome> biomes = bootstrap.lookup(Registries.BIOME);
		
		EntitySpawns(bootstrap, biomes);
	}
	
	private static final void EntitySpawns(BootstapContext<BiomeModifier> bootstrap, HolderGetter<Biome> biomes) {
		bootstrap.register(entKey("shadow_fey"), AddSpawnsBiomeModifier.singleSpawn(
				biomes.getOrThrow(FairyTags.Biomes.HasShadowFey),
				new SpawnerData(FairyEntities.ShadowFey.get(), 12, 1, 1)
				));
	}
}
