package com.chara.client;

import com.chara.SuperFastBoat;
import com.chara.entity.IceTier;
import com.chara.entity.WoodType;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;

/**
 * 30 个快船的模型层。
 * 层路径取 boat/&lt;变体ID&gt;，原版 BoatRenderer 会自动拼出贴图路径
 * textures/entity/boat/&lt;变体ID&gt;.png，因此不需要自定义渲染器。
 */
public final class ModModelLayers {
	@SuppressWarnings("unchecked")
	private static final ModelLayerLocation[][] LAYERS = (ModelLayerLocation[][])
			new ModelLayerLocation[WoodType.values().length][IceTier.values().length];

	static {
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				LAYERS[wood.ordinal()][tier.ordinal()] =
						new ModelLayerLocation(SuperFastBoat.id("boat/" + wood.variantId(tier)), "main");
			}
		}
	}

	private ModModelLayers() {
	}

	/** 注册全部模型层；模型几何直接复用原版 BoatModel。 */
	public static void register() {
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				ModelLayerRegistry.registerModelLayer(of(wood, tier), BoatModel::createBoatModel);
			}
		}
	}

	/** 取指定树种与冰底组合的模型层。 */
	public static ModelLayerLocation of(WoodType wood, IceTier tier) {
		return LAYERS[wood.ordinal()][tier.ordinal()];
	}
}
