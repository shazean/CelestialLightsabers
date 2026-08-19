package com.shim.celestial_lightsabers;

import com.mojang.logging.LogUtils;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestial_lightsabers.registry.CLItems;
import com.shim.celestial_lightsabers.registry.CLRecipes;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(CelestialLightsabers.MODID)
public class CelestialLightsabers {
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final String MODID = "celestial_lightsabers";

    public CelestialLightsabers() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        MinecraftForge.EVENT_BUS.register(this);

        CLItems.ITEMS.register(modEventBus);
        CLBlocks.BLOCKS.register(modEventBus);
        CLRecipes.SERIALIZERS.register(modEventBus);

    }
}