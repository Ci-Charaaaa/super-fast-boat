package com.chara.compat;

import com.chara.SuperFastBoat;
import com.chara.config.FastBoatConfig;
import com.chara.entity.IceTier;
import com.chara.entity.WoodType;
import com.chara.registry.ModItems;
import com.chara.some_interesting.Menu.ForgeRecipe;
import com.chara.some_interesting.api.ForgeRecipeApi;

import java.util.List;

/**
 * some-interesting「升锻台」兼容层。
 * <p>
 * 为每个标准木船树种 × 每种冰底各注册一条升锻台配方：
 * 工具槽放对应树种的原版木船，材料格 6/7/8 各放一个同种冰，产物为对应的快船物品。
 * 工作台配方需要绿宝石，升锻台不需要，相当于给已造出升锻台的玩家省下绿宝石。
 * <p>
 * 约定：全项目只有本类允许引用 {@code com.chara.some_interesting.*}；
 * 调用方必须先用 {@code FabricLoader#isModLoaded("some-interesting")} 守卫，
 * 这样未安装 some-interesting 时不会触发本类的类加载。
 */
public final class SomeInterestingCompat {
	private SomeInterestingCompat() {
	}

	/**
	 * 注册全部 30 条升锻台配方（10 树种 × 3 冰种）。
	 * <p>
	 * 由 {@code SuperFastBoat#onInitialize()} 在确认 some-interesting 已加载、
	 * 且本模组物品已注册之后调用。
	 */
	public static void register() {
		// 配置开关关闭时不注册任何升锻台配方
		if (!FastBoatConfig.get().enableUpgradeForgeRecipe) {
			return;
		}
		// 对方 API 版本不满足要求时直接放弃，不抛异常
		if (ForgeRecipeApi.API_VERSION < 1) {
			return;
		}

		int registered = 0;
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				ForgeRecipeApi.register(new ForgeRecipe(
						// 工具槽：只接受该树种的原版木船，避免跨树种合成
						stack -> stack.is(wood.vanillaBoat()),
						// 材料格：6/7/8 三格必须放同一种冰；未列出的格子必须为空（由 ForgeRecipe.matches 保证）
						List.of(
								new ForgeRecipe.GridPos(6, stack -> stack.is(tier.iceItem())),
								new ForgeRecipe.GridPos(7, stack -> stack.is(tier.iceItem())),
								new ForgeRecipe.GridPos(8, stack -> stack.is(tier.iceItem()))
						),
						ModItems.itemOf(wood, tier)));
				registered++;
			}
		}
		SuperFastBoat.LOGGER.info("[compat] 已注册 {} 条升锻台配方", registered);
	}
}
