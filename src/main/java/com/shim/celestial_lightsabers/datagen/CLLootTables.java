package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestial_lightsabers.registry.CLItems;
import com.shim.celestialexploration.registry.CelestialBlocks;
import com.shim.celestiallib.api.datagen.base.BaseLootTableProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

public class CLLootTables extends BaseLootTableProvider {

    public CLLootTables(DataGenerator dataGeneratorIn) {
        super(dataGeneratorIn);
    }

    @Override
    protected void addTables() {

        createOreTable(CLBlocks.KYBER_ORE.get(), CLItems.KYBER_CRYSTAL.get());

    }
}