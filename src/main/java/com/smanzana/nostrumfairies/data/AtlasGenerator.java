package com.smanzana.nostrumfairies.data;

import java.util.Optional;

import com.smanzana.nostrumfairies.NostrumFairies;

import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SpriteSourceProvider;

// Adapted from Twilight Forest's atlas generator
// https://github.com/TeamTwilight/twilightforest/blob/1.19.x/src/main/java/twilightforest/data/AtlasGenerator.java
public class AtlasGenerator extends SpriteSourceProvider {

	public AtlasGenerator(PackOutput output, ExistingFileHelper helper) {
		super(output, helper, NostrumFairies.MODID);
	}

	@Override
	protected void addSources() {
		// Fey sign icons
		this.atlas(BLOCKS_ATLAS).addSource(new SingleFile(NostrumFairies.Loc("block/logistics_gathering_block_icon"), Optional.empty()));
		this.atlas(BLOCKS_ATLAS).addSource(new SingleFile(NostrumFairies.Loc("block/logistics_farming_block_icon"), Optional.empty()));
		this.atlas(BLOCKS_ATLAS).addSource(new SingleFile(NostrumFairies.Loc("block/logistics_building_block_icon"), Optional.empty()));
		this.atlas(BLOCKS_ATLAS).addSource(new SingleFile(NostrumFairies.Loc("block/logistics_mining_block_icon"), Optional.empty()));
		this.atlas(BLOCKS_ATLAS).addSource(new SingleFile(NostrumFairies.Loc("block/logistics_woodcutting_block_icon"), Optional.empty()));
	}
}
