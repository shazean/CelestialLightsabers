package com.shim.celestial_lightsabers.events;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import com.shim.celestial_lightsabers.item.IDyeableItem;
import com.shim.celestial_lightsabers.registry.CLItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.model.ItemLayerModel;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = CelestialLightsabers.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CLClientEventBus {

    @SubscribeEvent
    public static void clientSetup(final FMLClientSetupEvent event) {

        event.enqueueWork(() -> ItemProperties.register(CLItems.IRON_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));
        event.enqueueWork(() -> ItemProperties.register(CLItems.ALUMINUM_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));
        event.enqueueWork(() -> ItemProperties.register(CLItems.GOLD_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));
        event.enqueueWork(() -> ItemProperties.register(CLItems.COPPER_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));
        event.enqueueWork(() -> ItemProperties.register(CLItems.STEEL_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));
        event.enqueueWork(() -> ItemProperties.register(CLItems.NETHERITE_LIGHTSABER.get(), new ResourceLocation("color"), (stack, level, living, id) -> IDyeableItem.getColorPredicate(stack)));

    }
}