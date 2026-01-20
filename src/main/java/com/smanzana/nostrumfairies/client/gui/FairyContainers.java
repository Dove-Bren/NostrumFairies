package com.smanzana.nostrumfairies.client.gui;

import com.smanzana.nostrumfairies.NostrumFairies;
import com.smanzana.nostrumfairies.client.gui.container.BufferChestGui;
import com.smanzana.nostrumfairies.client.gui.container.BuildingBlockGui;
import com.smanzana.nostrumfairies.client.gui.container.CraftingStationGui;
import com.smanzana.nostrumfairies.client.gui.container.CraftingStationSmallGui;
import com.smanzana.nostrumfairies.client.gui.container.FairyScreenGui;
import com.smanzana.nostrumfairies.client.gui.container.HomeBlockGui;
import com.smanzana.nostrumfairies.client.gui.container.InputChestGui;
import com.smanzana.nostrumfairies.client.gui.container.LogisticsSensorGui;
import com.smanzana.nostrumfairies.client.gui.container.OutputChestGui;
import com.smanzana.nostrumfairies.client.gui.container.OutputPanelGui;
import com.smanzana.nostrumfairies.client.gui.container.StorageChestGui;
import com.smanzana.nostrumfairies.client.gui.container.TemplateWandGui;

import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FairyContainers {
	
	public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(ForgeRegistries.MENU_TYPES, NostrumFairies.MODID);

	public static final RegistryObject<MenuType<BufferChestGui.BufferChestContainer>> BufferChest = MENU_TYPES.register(BufferChestGui.BufferChestContainer.ID, () -> IForgeMenuType.create(BufferChestGui.BufferChestContainer::FromNetwork));
	public static final RegistryObject<MenuType<BuildingBlockGui.BuildingBlockContainer>> BuildingBlock = MENU_TYPES.register(BuildingBlockGui.BuildingBlockContainer.ID, () -> IForgeMenuType.create(BuildingBlockGui.BuildingBlockContainer::FromNetwork));
	public static final RegistryObject<MenuType<CraftingStationGui.CraftingStationContainer>> CraftingStation = MENU_TYPES.register(CraftingStationGui.CraftingStationContainer.ID, () -> IForgeMenuType.create(CraftingStationGui.CraftingStationContainer::FromNetwork));
	public static final RegistryObject<MenuType<CraftingStationSmallGui.CraftingStationSmallContainer>> CraftingStationSmall = MENU_TYPES.register(CraftingStationSmallGui.CraftingStationSmallContainer.ID, () -> IForgeMenuType.create(CraftingStationSmallGui.CraftingStationSmallContainer::FromNetwork));
	public static final RegistryObject<MenuType<FairyScreenGui.FairyScreenContainer>> FairyScreen = MENU_TYPES.register(FairyScreenGui.FairyScreenContainer.ID, () -> IForgeMenuType.create(FairyScreenGui.FairyScreenContainer::FromNetwork));
	public static final RegistryObject<MenuType<HomeBlockGui.HomeBlockContainer>> HomeBlock = MENU_TYPES.register(HomeBlockGui.HomeBlockContainer.ID, () -> IForgeMenuType.create(HomeBlockGui.HomeBlockContainer::FromNetwork));
	public static final RegistryObject<MenuType<InputChestGui.InputChestContainer>> InputChest = MENU_TYPES.register(InputChestGui.InputChestContainer.ID, () -> IForgeMenuType.create(InputChestGui.InputChestContainer::FromNetwork));
	public static final RegistryObject<MenuType<LogisticsSensorGui.LogisticsSensorContainer>> LogisticsSensor = MENU_TYPES.register(LogisticsSensorGui.LogisticsSensorContainer.ID, () -> IForgeMenuType.create(LogisticsSensorGui.LogisticsSensorContainer::FromNetwork));
	public static final RegistryObject<MenuType<OutputChestGui.OutputChestContainer>> OutputChest = MENU_TYPES.register(OutputChestGui.OutputChestContainer.ID, () -> IForgeMenuType.create(OutputChestGui.OutputChestContainer::FromNetwork));
	public static final RegistryObject<MenuType<OutputPanelGui.OutputPanelContainer>> OutputPanel = MENU_TYPES.register(OutputPanelGui.OutputPanelContainer.ID, () -> IForgeMenuType.create(OutputPanelGui.OutputPanelContainer::FromNetwork));
	public static final RegistryObject<MenuType<StorageChestGui.StorageChestContainer>> StorageChest = MENU_TYPES.register(StorageChestGui.StorageChestContainer.ID, () -> IForgeMenuType.create(StorageChestGui.StorageChestContainer::FromNetwork));
	public static final RegistryObject<MenuType<TemplateWandGui.TemplateWandContainer>> TemplateWand = MENU_TYPES.register(TemplateWandGui.TemplateWandContainer.ID, () -> IForgeMenuType.create(TemplateWandGui.TemplateWandContainer::FromNetwork));
	
}
