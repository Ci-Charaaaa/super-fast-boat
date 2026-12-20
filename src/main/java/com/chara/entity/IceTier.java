package com.chara.entity;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

/**
 * 三种冰底：决定制作材料、船底贴图、船底冰面摩擦与末速。
 * 木种只影响外观，速度只由冰底决定。
 */
public enum IceTier {
	ICE("ice", Items.ICE, 0.98F),
	PACKED_ICE("packed_ice", Items.PACKED_ICE, 0.98F),
	BLUE_ICE("blue_ice", Items.BLUE_ICE, 0.989F);

	/** ID 后缀，如 packed_ice。 */
	private final String idSuffix;
	/** 制作该冰底快船所需、也是升锻台材料所用的原版冰物品。 */
	private final Item iceItem;
	/** 船底冰面给船的水平阻力系数（原版冰/浮冰 0.98，蓝冰 0.989）。 */
	private final float friction;

	IceTier(String idSuffix, Item iceItem, float friction) {
		this.idSuffix = idSuffix;
		this.iceItem = iceItem;
		this.friction = friction;
	}

	public String idSuffix() {
		return idSuffix;
	}

	public Item iceItem() {
		return iceItem;
	}

	public float friction() {
		return friction;
	}
}
