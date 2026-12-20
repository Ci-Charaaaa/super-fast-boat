package com.chara.entity;

import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

/**
 * 冰道快船的速度鸭子接口，由 {@link FastBoat} 实现、由速度 mixin 调用。
 */
public interface IceRoadBoat {
	/**
	 * 计算本 tick 应使用的水平阻力系数。
	 *
	 * @param vanillaDrag 原版在当前状态下会使用的阻力
	 *                    （水面/空中 0.9、水下 0.45、陆地 = 脚下地面摩擦）
	 * @param status      船当前所处状态
	 * @return 实际使用的阻力；返回 vanillaDrag 表示不改
	 */
	float fastBoatEffectiveDrag(float vanillaDrag, AbstractBoat.Status status);
}
