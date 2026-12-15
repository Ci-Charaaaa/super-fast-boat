package com.chara.mixin;

import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AbstractBoat.class)
public abstract class AbstractBoatSpeedMixin {
	// TODO: replace the horizontal drag used by floatBoat for fast boats
}
