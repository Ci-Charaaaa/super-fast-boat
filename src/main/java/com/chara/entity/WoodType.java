package com.chara.entity;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/**
 * 10 个标准木船树种（不含竹筏与箱船）。
 * 每个树种对应一种原版木船物品，以及 3 个冰底快船的 ID 前缀。
 */
public enum WoodType {
	OAK("oak", Items.OAK_BOAT),
	SPRUCE("spruce", Items.SPRUCE_BOAT),
	BIRCH("birch", Items.BIRCH_BOAT),
	JUNGLE("jungle", Items.JUNGLE_BOAT),
	ACACIA("acacia", Items.ACACIA_BOAT),
	DARK_OAK("dark_oak", Items.DARK_OAK_BOAT),
	MANGROVE("mangrove", Items.MANGROVE_BOAT),
	CHERRY("cherry", Items.CHERRY_BOAT),
	PALE_OAK("pale_oak", Items.PALE_OAK_BOAT),
	POPLAR("poplar", Items.POPLAR_BOAT);

	/** 原版树种 ID，如 birch。 */
	private final String id;
	/** 该树种的原版木船物品，作为工作台/升锻台配方的输入。 */
	private final Item vanillaBoat;
	/** 该树种快船物品/实体 ID 的前缀。 */
	private final String productPrefix;

	WoodType(String id, Item vanillaBoat) {
		this.id = id;
		this.vanillaBoat = vanillaBoat;
		// 橡木沿用短 ID（fast_boat_<冰种>），其余树种为 fast_boat_<树种>_<冰种>
		this.productPrefix = "oak".equals(id) ? "fast_boat_" : "fast_boat_" + id + "_";
	}

	public String id() {
		return id;
	}

	public Item vanillaBoat() {
		return vanillaBoat;
	}

	/** 该树种 + 冰底对应的快船 ID 路径，例如 fast_boat_birch_ice。 */
	public String variantId(IceTier tier) {
		return productPrefix + tier.idSuffix();
	}
}
