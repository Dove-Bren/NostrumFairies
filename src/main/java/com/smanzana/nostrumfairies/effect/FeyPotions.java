package com.smanzana.nostrumfairies.effect;

import java.util.function.Supplier;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.items.FairyItems;
import com.smanzana.nostrummagica.effect.NostrumPotions;
import com.smanzana.nostrummagica.effect.NostrumPotions.PotionIngredient;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = NostrumFairies.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public enum FeyPotions {

	FEY_VISIBILITY("fey-visibility", () -> FeyEffects.feyVisibility.get().getEffectName(), () -> new MobEffectInstance(FeyEffects.feyVisibility.get(), 2 * 60)),
	FEY_VISIBILITY_EXTENDED("extended_fey-visibility", () -> FeyEffects.feyVisibility.get().getEffectName(), () -> new MobEffectInstance(FeyEffects.feyVisibility.get(), 2 * 8 * 60));
	
	private final String registryName;
	private final Supplier<String> effectNameSupp;
	private final Supplier<MobEffectInstance> effectsSupp;
	
	private Potion type;
	
	private FeyPotions(String registryName, Supplier<String> effectName, Supplier<MobEffectInstance> effects) {
		// Note: using suppliers because effects won't be set up when enum is done.
		this.registryName = registryName;
		this.effectNameSupp = effectName;
		this.effectsSupp = effects;
	}
	
	protected Potion getTypeInternal() {
		if (type == null) {
			this.type = new Potion(effectNameSupp.get(), effectsSupp.get());
		}
		return this.type;
	}
	
	public Potion getType() {
		return getTypeInternal();
	}
	
	@SubscribeEvent
	public static void register(RegisterEvent event) {
		event.register(ForgeRegistries.Keys.POTIONS, (helper) -> {
			for (FeyPotions wrapper : FeyPotions.values()) {
				helper.register(wrapper.registryName, wrapper.getTypeInternal());
			}
		});
	}
	
	@SubscribeEvent
	public static final void registerPotionMixes(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
		// Mana regen potion
	    	BrewingRecipeRegistry.addRecipe(new PotionIngredient(Potions.THICK),
	    			Ingredient.of(FairyItems.feyTears.get()),
	    			NostrumPotions.MakePotion(FeyPotions.FEY_VISIBILITY.getType()));
	    	
	    	BrewingRecipeRegistry.addRecipe(new PotionIngredient(FeyPotions.FEY_VISIBILITY.getType()),
	    			Ingredient.of(Tags.Items.DUSTS_REDSTONE),
	    			NostrumPotions.MakePotion(FeyPotions.FEY_VISIBILITY_EXTENDED.getType()));
		});
	}
}
