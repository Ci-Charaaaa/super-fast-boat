package com.chara.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class FastBoat extends Boat implements IceRoadBoat {
	public FastBoat(EntityType<? extends Boat> entityType, Level level, IceTier tier, Supplier<Item> dropItem) {
		super(entityType, level, dropItem);
		// TODO: implement ice-road speed behavior
	}
}
