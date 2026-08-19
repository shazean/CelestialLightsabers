package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.forge.event.lifecycle.GatherDataEvent;

@Mod.EventBusSubscriber(modid = CelestialLightsabers.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();

        if (event.includeServer()) {
            generator.addProvider(new CLRecipeGen(generator));
            generator.addProvider(new CLLootTables(generator));
            CLBlockTags blockTags = new CLBlockTags(generator, helper);

            generator.addProvider(blockTags);
            generator.addProvider(new CLItemTags(generator, blockTags, helper));
            generator.addProvider(new CLAsteroidOres(generator, helper));

        }
        if (event.includeClient()) {
            generator.addProvider(new CLBlockStates(generator, helper));
            generator.addProvider(new CLItemModels(generator, helper));
            generator.addProvider(new CLLangProvider(generator, "en_us"));
            generator.addProvider(new CLAdvancements(generator, helper));

        }
    }

}
