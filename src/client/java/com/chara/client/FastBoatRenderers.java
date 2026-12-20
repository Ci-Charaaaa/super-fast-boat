package com.chara.client;

import com.chara.entity.IceTier;
import com.chara.entity.WoodType;
import com.chara.registry.ModEntityTypes;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;

/**
 * 快船实体渲染器注册。
 * 每个变体注册一个原版 BoatRenderer，各自绑定自己的模型层（贴图随之确定）。
 */
public final class FastBoatRenderers {
	private FastBoatRenderers() {
	}

	/** 为全部 30 个快船实体类型注册渲染器；必须在模型层注册之后调用。 */
	public static void register() {
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				EntityRenderers.register(
						BuiltInClientRegistries.ENTITY_RENDERER,
						ModEntityTypes.get(wood, tier),
						ctx -> new BoatRenderer(ctx, ModModelLayers.of(wood, tier)));
			}
		}
	}
}
