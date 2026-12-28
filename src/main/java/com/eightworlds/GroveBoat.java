package com.eightworlds;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public final class GroveBoat extends Boat {
    public GroveBoat(EntityType<Boat> type, Level level) { super(type, level); }

    @Override public Item getDropItem() {
        return GroveTransport.BOAT_ITEMS.getOrDefault(getType(), Items.OAK_BOAT);
    }
}
