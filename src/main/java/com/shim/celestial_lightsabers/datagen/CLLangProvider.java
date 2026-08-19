package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestial_lightsabers.registry.CLItems;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;

public class CLLangProvider extends LanguageProvider {

    public CLLangProvider(DataGenerator gen, String locale) {
        super(gen, CelestialLightsabers.MODID, locale);
    }

    @Override
    protected void addTranslations() {

        for (RegistryObject<? extends Block> block : CLBlocks.BLOCK_LANG_EN_US.keySet()) this.add(block.get(), CLBlocks.BLOCK_LANG_EN_US.get(block));
        for (RegistryObject<? extends Item> item : CLItems.ITEM_LANG_EN_US.keySet()) this.add(item.get(), CLItems.ITEM_LANG_EN_US.get(item));


    }
}
