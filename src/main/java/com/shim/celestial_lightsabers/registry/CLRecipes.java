package com.shim.celestial_lightsabers.registry;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.recipes.DyedRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CLRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, CelestialLightsabers.MODID);

    public static final RegistryObject<RecipeSerializer<DyedRecipe>> DYED_CRAFTING_SERIALIZER = SERIALIZERS.register("dyed_crafting", () -> DyedRecipe.Serializer.INSTANCE);

}