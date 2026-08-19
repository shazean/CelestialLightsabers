package com.shim.celestial_lightsabers.registry;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.item.LightsaberItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.client.model.ItemLayerModel;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class CLItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CelestialLightsabers.MODID);

    public static final Map<RegistryObject<? extends Item>, String> ITEM_LANG_EN_US = new HashMap<>();

    public static <T extends Item> RegistryObject<T> registerItem(String nameIn, String localizationIn, Supplier<T> itemIn) {
        RegistryObject<T> item = ITEMS.register(nameIn, itemIn);
        ITEM_LANG_EN_US.put(item, localizationIn);
        return item;
    }

    public static <T extends Item> RegistryObject<T> registerItemNoName(String nameIn, Supplier<T> itemIn) {
        RegistryObject<T> item = ITEMS.register(nameIn, itemIn);
        return item;
    }

    public static final Item.Properties WEAPON_PROP = new Item.Properties().tab(CreativeModeTab.TAB_COMBAT);
    public static final Item.Properties ITEM_PROP = new Item.Properties().tab(CreativeModeTab.TAB_MISC);


    public static final RegistryObject<Item> IRON_LIGHTSABER = registerItem("iron_lightsaber", "Iron Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));
    public static final RegistryObject<Item> ALUMINUM_LIGHTSABER = registerItem("aluminum_lightsaber", "Aluminum Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));
    public static final RegistryObject<Item> GOLD_LIGHTSABER = registerItem("gold_lightsaber", "Gold Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));
    public static final RegistryObject<Item> COPPER_LIGHTSABER = registerItem("copper_lightsaber", "Copper Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));
    public static final RegistryObject<Item> STEEL_LIGHTSABER = registerItem("steel_lightsaber", "Steel Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));
    public static final RegistryObject<Item> NETHERITE_LIGHTSABER = registerItem("netherite_lightsaber", "Netherite Lightsaber", () -> new LightsaberItem(CLTiers.LIGHTSABER, 3, -2.4F, new Item.Properties().tab(CreativeModeTab.TAB_COMBAT)));


    public static final RegistryObject<Item> KYBER_CRYSTAL = registerItem("kyber_crystal", "Kyber Crystal", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_MISC)));


}
