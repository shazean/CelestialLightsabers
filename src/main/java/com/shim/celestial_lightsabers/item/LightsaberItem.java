package com.shim.celestial_lightsabers.item;

import net.minecraft.world.item.*;

public class LightsaberItem extends SwordItem implements IDyeableItem {
    public LightsaberItem(Tier tier, int damage, float speed, Properties properties) {
        super(tier, damage, speed, properties);
    }
}
