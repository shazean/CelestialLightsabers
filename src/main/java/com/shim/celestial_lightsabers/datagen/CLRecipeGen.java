package com.shim.celestial_lightsabers.datagen;

import com.shim.celestial_lightsabers.registry.CLItems;
import com.shim.celestialexploration.registry.CelestialItems;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class CLRecipeGen extends RecipeProvider {

    public CLRecipeGen(DataGenerator generatorIn) {
        super(generatorIn);
    }

    @Override
    protected void buildCraftingRecipes(Consumer<FinishedRecipe> consumer) {

        dyedLightsaber(CLItems.IRON_LIGHTSABER.get(), Items.IRON_INGOT, consumer);
        dyedLightsaber(CLItems.ALUMINUM_LIGHTSABER.get(), CelestialItems.ALUMINUM_INGOT.get(), consumer);
        dyedLightsaber(CLItems.GOLD_LIGHTSABER.get(), Items.GOLD_INGOT, consumer);
        dyedLightsaber(CLItems.COPPER_LIGHTSABER.get(), Items.COPPER_INGOT, consumer);
        dyedLightsaber(CLItems.STEEL_LIGHTSABER.get(), CelestialItems.STEEL_INGOT.get(), consumer);
        dyedLightsaber(CLItems.NETHERITE_LIGHTSABER.get(), Items.NETHERITE_INGOT, consumer);

    }

    private String name(ItemLike block) {
        return block.asItem().getRegistryName().getPath();
    }


    public void dyedLightsaber(ItemLike lightsaber, ItemLike hiltIngot, Consumer<FinishedRecipe> consumer) {
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.RED).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.GANYMEDE_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "red_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.ORANGE).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.RHEA_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "orange_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.YELLOW).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.TITAN_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "yellow_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.LIME).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.IO_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "lime_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.GREEN).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.DIONE_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "green_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.CYAN).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.EUROPA_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "cyan_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.LIGHT_BLUE).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.ENCELADUS_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "light_blue_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.BLUE).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.MOON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "blue_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.PURPLE).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.TRITON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "purple_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.MAGENTA).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.CALLISTO_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "magenta_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.PINK).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.TITANIA_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "pink_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.WHITE).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.WHITE_MOON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "white_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.LIGHT_GRAY).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.LIGHT_GREY_MOON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "light_gray_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.GRAY).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.GREY_MOON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "gray_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.BLACK).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.OBERON_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "black_" + name(hiltIngot) + "_lightsaber");
        DyedRecipeBuilder.shaped(lightsaber, DyeColor.BROWN).pattern("D").pattern("K").pattern("H").define('D', CelestialItems.IAPETUS_DUST.get()).define('K', CLItems.KYBER_CRYSTAL.get()).define('H', hiltIngot).unlockedBy(name(hiltIngot), has(hiltIngot)).save(consumer, "brown_" + name(hiltIngot) + "_lightsaber");
    }
}
