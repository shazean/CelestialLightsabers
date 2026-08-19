package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;

public class CLBlockTags extends BlockTagsProvider {

    public CLBlockTags(DataGenerator generator, ExistingFileHelper helper) {
        super(generator, CelestialLightsabers.MODID, helper);

    }

    @Override
    protected void addTags() {

        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(CLBlocks.KYBER_ORE.get());

        tag(Tags.Blocks.ORE_RATES_SINGULAR).add(CLBlocks.KYBER_ORE.get());

    }
}
