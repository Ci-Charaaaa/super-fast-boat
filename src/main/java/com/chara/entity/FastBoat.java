package com.chara.entity;

import com.chara.config.FastBoatConfig;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

/**
 * 冰底快船实体：只覆盖阻力计算，操控、碰撞、浮力全部沿用原版船。
 */
public class FastBoat extends Boat implements IceRoadBoat {
	/** 末速系数：原版推力 0.04 blocks/tick 换算成 blocks/s 就是 0.8。 */
	private static final double SPEED_FACTOR = 0.8;
	/** 原版水面末速 8.0 blocks/s；只有比水面更滑的表面才叠算额外速度。 */
	private static final double WATER_SPEED = 8.0;

	private final IceTier tier;

	public FastBoat(EntityType<? extends Boat> entityType, Level level, IceTier tier, Supplier<Item> dropItem) {
		super(entityType, level, dropItem);
		this.tier = tier;
	}

	/** 该快船的冰底类型。 */
	public IceTier tier() {
		return tier;
	}

	@Override
	public float fastBoatEffectiveDrag(float vanillaDrag, AbstractBoat.Status status) {
		// 只在水中和陆地上生效；空中、水下保持原版阻力
		if (status != AbstractBoat.Status.IN_WATER && status != AbstractBoat.Status.ON_LAND) {
			return vanillaDrag;
		}
		FastBoatConfig cfg = FastBoatConfig.get();

		// 船底自带冰面末速：0.8 / (1 - 摩擦)；冰/浮冰 40.0，蓝冰 72.7 blocks/s
		double vBoat = SPEED_FACTOR / (1.0 - tier.friction());
		// 当前表面原版末速；drag >= 1 视为无限滑（防御分支）
		double vSurface = vanillaDrag >= 1.0F
				? Double.MAX_VALUE
				: SPEED_FACTOR / (1.0 - vanillaDrag);
		// 只有比水面更滑的表面（冰、蓝冰等）才叠算额外速度
		double bonus = Math.max(0.0, vSurface - WATER_SPEED);
		double target = Math.min(cfg.maxSpeed, vBoat + cfg.iceRoadStacking * bonus);

		// 防御：配置异常导致目标速度过低时维持原版
		if (target <= SPEED_FACTOR) {
			return vanillaDrag;
		}
		// 由目标末速反推需要的阻力：v = 0.8 / (1 - d)  =>  d = 1 - 0.8 / v
		return (float) (1.0 - SPEED_FACTOR / target);
	}
}
