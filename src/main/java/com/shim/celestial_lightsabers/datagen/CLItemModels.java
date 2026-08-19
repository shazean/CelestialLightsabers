package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.registry.CLBlocks;
import com.shim.celestial_lightsabers.registry.CLItems;
import com.shim.celestialexploration.entity.DyeType;
import com.shim.celestiallib.api.datagen.base.BaseItemModels;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.loaders.ItemLayersModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

public class CLItemModels extends BaseItemModels {

    public CLItemModels(DataGenerator generator, ExistingFileHelper existingFileHelper) {
        super(generator, CelestialLightsabers.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        lightsaberItem(CLItems.ALUMINUM_LIGHTSABER.get(), "aluminum", "blue");
        lightsaberItem(CLItems.IRON_LIGHTSABER.get(), "iron", "green");
        lightsaberItem(CLItems.GOLD_LIGHTSABER.get(), "gold", "purple");
        lightsaberItem(CLItems.COPPER_LIGHTSABER.get(), "copper", "pink");
        lightsaberItem(CLItems.STEEL_LIGHTSABER.get(), "steel", "red");
        lightsaberItem(CLItems.NETHERITE_LIGHTSABER.get(), "netherite", "black");

        generatedItem(CLItems.KYBER_CRYSTAL.get());

        generatedBlockItem(CLBlocks.KYBER_ORE.get());

    }

    public void lightsaberItem(ItemLike item, String lightsaberResourceType, String defaultColor) {
        this.withExistingParent(this.name(item), modLoc("item/lightsaber"))
                .texture("layer0", modLoc("item/" + defaultColor + "_blade")).texture("layer1", modLoc("item/" + lightsaberResourceType + "_hilt")).customLoader(ItemLayersModelBuilder::begin).fullbright(0).end()
                .override().predicate(mcLoc("color"), 0.0F).model(this.lightsaber(item, "white", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.0625F).model(this.lightsaber(item, "orange", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.125F).model(this.lightsaber(item, "magenta", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.1875F).model(this.lightsaber(item, "light_blue", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.25F).model(this.lightsaber(item, "yellow", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.3125F).model(this.lightsaber(item, "lime", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.375F).model(this.lightsaber(item, "pink", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.4375F).model(this.lightsaber(item, "gray", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.5F).model(this.lightsaber(item, "light_gray", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.5625F).model(this.lightsaber(item, "cyan", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.625F).model(this.lightsaber(item, "purple", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.6875F).model(this.lightsaber(item, "blue", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.75F).model(this.lightsaber(item, "brown", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.8125F).model(this.lightsaber(item, "green", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.875F).model(this.lightsaber(item, "red", lightsaberResourceType)).end()
                .override().predicate(mcLoc("color"), 0.9375F).model(this.lightsaber(item, "black", lightsaberResourceType)).end();
    }
    
    ItemModelBuilder lightsaber(ItemLike item, String color, String resourceType) {
        return  this.withExistingParent(color + "_" + this.name(item), modLoc("item/lightsaber")).texture("layer0", blade(color)).texture("layer1", hilt(resourceType)).customLoader(ItemLayersModelBuilder::begin).fullbright(0).end();
    }

    private ResourceLocation blade(String color) {
        return modLoc("item/" + color + "_blade");
    }

    private ResourceLocation hilt(String resourceType) {
        return modLoc("item/" + resourceType + "_hilt");
    }
}
