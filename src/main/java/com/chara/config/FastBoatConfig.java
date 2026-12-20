package com.chara.config;

/**
 * 模组配置（config/super-fast-boat.json）。
 * 字段公开，可直接被 Gson 读写；单例由加载器替换。修改后需重启游戏生效。
 */
public class FastBoatConfig {
	/** maxSpeed 默认值（blocks/s）。 */
	public static final double DEFAULT_MAX_SPEED = 140.0;
	/** maxSpeed 允许下限：低于原版水面末速 8 没有意义。 */
	public static final double MIN_MAX_SPEED = 8.0;
	/** maxSpeed 允许上限。 */
	public static final double MAX_MAX_SPEED = 512.0;
	/** iceRoadStacking 默认值。 */
	public static final double DEFAULT_ICE_ROAD_STACKING = 1.0;
	public static final double MIN_ICE_ROAD_STACKING = 0.0;
	public static final double MAX_ICE_ROAD_STACKING = 1.0;

	private static FastBoatConfig INSTANCE = new FastBoatConfig();

	public static FastBoatConfig get() {
		return INSTANCE;
	}

	public static void set(FastBoatConfig config) {
		INSTANCE = config;
	}

	public String _readme_1 = "=== Super Fast Boat 模组配置文件 / Config File ===";
	public String _readme_2 = "修改后需重启游戏生效 / Restart game after modification";
	public String _readme_3 = "maxSpeed: 目标末速上限，单位 blocks/s，范围 8-512，默认 140";
	public String _readme_4 = "iceRoadStacking: 真实冰面叠算系数，范围 0-1，0 表示不叠算，默认 1.0";
	public String _readme_5 = "enableUpgradeForgeRecipe: 是否注册 some-interesting 升锻台彩蛋配方";

	/** 目标末速上限（blocks/s）。 */
	public double maxSpeed = DEFAULT_MAX_SPEED;
	/** 真实冰面叠算系数，0 表示不叠算。 */
	public double iceRoadStacking = DEFAULT_ICE_ROAD_STACKING;
	/** 是否注册 some-interesting 升锻台配方。 */
	public boolean enableUpgradeForgeRecipe = true;
}
