package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestialexploration.CelestialExploration;
import com.shim.celestialexploration.datagen.util.AsteroidOreBuilder;
import com.shim.celestialexploration.datagen.util.AsteroidOreProvider;
import com.shim.celestialexploration.registry.CelestialBlocks;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.function.Consumer;

public class CLAsteroidOres extends AsteroidOreProvider {
    public CLAsteroidOres(DataGenerator generatorIn, ExistingFileHelper fileHelperIn) {
        super(generatorIn, CelestialLightsabers.MODID, fileHelperIn);
    }

    @Override
    protected void register(Consumer<AsteroidOreBuilder> consumer, ExistingFileHelper fileHelper) {

        AsteroidOreBuilder.builder().ore(CLBlocks.KYBER_ORE.get()).weight(3).frequency(0.1F).save(consumer, new ResourceLocation(CelestialLightsabers.MODID, "kyber_crystal"));
    }
}
