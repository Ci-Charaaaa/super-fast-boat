package com.chara.mixin;

import com.chara.entity.IceRoadBoat;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * 速度 mixin：只改 {@code floatBoat()} 里用于水平拖拽的阻力乘数。
 * 推力（controlBoat）、浮力、碰撞与控制逻辑全部不动。
 */
@Mixin(AbstractBoat.class)
public abstract class AbstractBoatSpeedMixin {
	/** 船的当前状态，由原版每次 tick 开头刷新。 */
	@Shadow
	private AbstractBoat.Status status;

	/**
	 * floatBoat() 在算出阻力 f 之后会调用一次 getDeltaMovement()（第 2 次调用），
	 * 随后按 {@code (v.x * f, v.y + 重力修正, v.z * f)} 更新速度。
	 * 这里在读取时把水平分量预乘 {@code k = 有效阻力 / f}：
	 * 原版再乘 f 后等于乘有效阻力，竖直分量保持不变。
	 */
	@Redirect(
			method = "floatBoat",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;getDeltaMovement()Lnet/minecraft/world/phys/Vec3;",
					ordinal = 1
			)
	)
	private Vec3 superFastBoat$scaleCarriedVelocity(AbstractBoat self) {
		Vec3 original = self.getDeltaMovement();
		if (!(self instanceof IceRoadBoat boat)) {
			return original;
		}

		// 与 floatBoat 内部局部变量 f 的取值保持一致；此时尚未发生位移，getGroundFriction() 结果与 f 相同
		float vanillaDrag = switch (status) {
			case IN_WATER, UNDER_FLOWING_WATER, IN_AIR -> 0.9F;
			case UNDER_WATER -> 0.45F;
			case ON_LAND -> self.getGroundFriction();
		};

		float effective = boat.fastBoatEffectiveDrag(vanillaDrag, status);
		if (effective == vanillaDrag || vanillaDrag == 0.0F) {
			return original;
		}

		float k = effective / vanillaDrag;
		return original.multiply(k, 1.0, k); // 只缩放水平分量
	}
}
