package com.shim.celestial_lightsabers.item;

import com.shim.celestial_lightsabers.CelestialLightsabers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public interface IDyeableItem {

    String COLOR_TAG = "dye_color";

    default int getColor(@Nonnull ItemStack itemStack) {
        CompoundTag tag = itemStack.getTagElement("display");
        if (tag != null && tag.contains(COLOR_TAG, 99)) return this.validateColorRange(tag.getInt(COLOR_TAG));
        return DyeColor.WHITE.getId();
    }

    default int validateColorRange(int color) {
        return Mth.clamp(color, 0, 15);
    }

    @Nullable
    default DyeColor getDyeColor(@Nonnull ItemStack itemStack) {
        return DyeColor.byId(this.getColor(itemStack));
    }

    default void clearColor(ItemStack itemStack) {
        this.setColor(itemStack, DyeColor.WHITE.getId());
    }

    default void setColor(ItemStack itemStack, int color) {
        itemStack.getOrCreateTagElement("display").putInt(COLOR_TAG, Mth.clamp(color, 0, 15));
    }

    default void setColor(ItemStack itemStack, DyeColor dyeColor) {
        this.setColor(itemStack, dyeColor.getId());
    }

    static int getMaterialColor(@Nonnull ItemStack itemStack) {
        if (itemStack.getItem() instanceof IDyeableItem) {
            CompoundTag tag = itemStack.getTagElement("display");
            if (tag != null && tag.contains(COLOR_TAG, 99)) {
                int color = tag.getInt(COLOR_TAG);
                if (color >= 0) return DyeColor.byId(color).getMaterialColor().col;
            }
        }
        return -1;
    }

    static float getColorPredicate(ItemStack itemStack) {
        if (itemStack.getItem() instanceof IDyeableItem) {
            CompoundTag tag = itemStack.getTagElement("display");
            if (tag != null && tag.contains(COLOR_TAG, 99)) {
                int color = tag.getInt(COLOR_TAG);
                if (color >= 0) {
                    return color / 16.0F;
                }
            }
        }
        return 0.0F;
    }
}
