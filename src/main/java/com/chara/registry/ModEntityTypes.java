package com.chara.registry;

import com.chara.SuperFastBoat;
import com.chara.entity.FastBoat;
import com.chara.entity.IceTier;
import com.chara.entity.WoodType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/**
 * 快船实体类型注册：10 树种 × 3 冰种 = 30 个独立 EntityType。
 * 变体由 EntityType 唯一决定，不需要在 NBT 中额外保存。
 */
public final class ModEntityTypes {
	@SuppressWarnings("unchecked")
	private static final EntityType<FastBoat>[][] TYPES = (EntityType<FastBoat>[][])
			new EntityType<?>[WoodType.values().length][IceTier.values().length];

	private ModEntityTypes() {
	}

	/** 注册全部实体类型；必须在 ModItems 之前调用（物品的 spawns 需要实体类型）。 */
	public static void initialize() {
		for (WoodType wood : WoodType.values()) {
			for (IceTier tier : IceTier.values()) {
				TYPES[wood.ordinal()][tier.ordinal()] = register(wood, tier);
			}
		}
		SuperFastBoat.LOGGER.info("已注册 {} 个快船实体类型",
				WoodType.values().length * IceTier.values().length);
	}

	private static EntityType<FastBoat> register(WoodType wood, IceTier tier) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(
				Registries.ENTITY_TYPE, SuperFastBoat.id(wood.variantId(tier)));
		EntityType<FastBoat> type = EntityType.Builder.<FastBoat>of(
						(entityType, level) -> new FastBoat(
								entityType, level, tier, () -> ModItems.itemOf(wood, tier)),
						MobCategory.MISC)
				.sized(1.375F, 0.5625F) // 沿用原版船尺寸
				.clientTrackingRange(10)
				.build(key);
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
	}

	/** 取指定树种与冰底组合的实体类型。 */
	public static EntityType<FastBoat> get(WoodType wood, IceTier tier) {
		return TYPES[wood.ordinal()][tier.ordinal()];
	}
}
