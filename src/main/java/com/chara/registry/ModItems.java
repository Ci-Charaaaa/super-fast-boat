package com.chara.registry;

import com.chara.SuperFastBoat;
import com.chara.entity.IceTier;
import com.chara.entity.WoodType;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

/**
 * 快船物品注册与创造模式标签页。
 * 物品放置逻辑沿用原版 {@link BoatItem}，实体类型由 ENTITY_DATA 组件决定。
 */
public final class ModItems {
	@SuppressWarnings("unchecked")
	private static final BoatItem[][] ITEMS = (BoatItem[][])
			new BoatItem[WoodType.values().length][IceTier.values().length];

	private ModItems() {
	}

	/** 注册 30 个快船物品并加入「工具与实用物品」创造标签页；须在 ModEntityTypes 之后调用。 */
	public static void initialize() {
		// 使用枚举挨个注册
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				ITEMS[wood.ordinal()][tier.ordinal()] = register(wood, tier);
			}
		}
		// 创造模式标签页：全部快船物品放进原版「工具与实用物品」页
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
			for (WoodType wood : WoodType.values()) {
				for (IceTier tier : IceTier.values()) {
					output.accept(itemOf(wood, tier));
				}
			}
		});
	}

	private static BoatItem register(WoodType wood, IceTier tier) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SuperFastBoat.id(wood.variantId(tier)));
		BoatItem item = new BoatItem(new Item.Properties()
				.setId(key)                               // 26.4 物品必须绑定自己的 key
				.stacksTo(1)                              // 与原版船一致
				.spawns(ModEntityTypes.get(wood, tier))); // 写入 ENTITY_DATA：放下后就是这个变体的实体
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}

	/** 取指定树种与冰底组合的快船物品。 */
	public static BoatItem itemOf(WoodType wood, IceTier tier) {
		return ITEMS[wood.ordinal()][tier.ordinal()];
	}
}
