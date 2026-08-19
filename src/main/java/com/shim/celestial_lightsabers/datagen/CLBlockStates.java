package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestiallib.api.datagen.base.BaseBlockStates;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.ExistingFileHelper;

public class CLBlockStates extends BaseBlockStates {

    public CLBlockStates(DataGenerator gen, ExistingFileHelper helper) {
        super(gen, CelestialLightsabers.MODID, helper);

    }

    @Override
    protected void registerStatesAndModels() {

        simpleBlock(CLBlocks.KYBER_ORE.get());
    }
}
