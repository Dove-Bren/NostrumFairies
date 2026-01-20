package com.smanzana.nostrumfairies.loot;

import javax.annotation.Nonnull;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.smanzana.nostrumfairies.items.FairyItems;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;

public class TokenDropMod extends LootModifier {
	
	public static final String ID = "token_drop";
	
	public TokenDropMod(LootItemCondition[] conditionsIn) {
		super(conditionsIn);
	}
	
	@Override
	@Nonnull
	public ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> loot, LootContext context) {
		loot.add(new ItemStack(FairyItems.feyGolemToken.get(), 1));
		return loot;
	}
	
	@Override
	public Codec<? extends IGlobalLootModifier> codec() {
		return FairyLootMods.addItem.get();
	}
	
	public static Codec<TokenDropMod> CODEC = RecordCodecBuilder.create(inst -> LootModifier.codecStart(inst)
			.apply(inst, TokenDropMod::new)
	);

}
