package com.smanzana.nostrumfairies.tags;

import com.smanzana.nostrumfairies.NostrumFairies;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class FairyTags {

	public static final class Biomes {
		
		public static final TagKey<Biome> HasShadowFey = tag("entity/shadow_fey");
		
		private static TagKey<Biome> tag(String path) {
			return TagKey.create(Registries.BIOME, NostrumFairies.Loc(path));
		}
	}
	
}
