package com.chara.config;

import com.chara.SuperFastBoat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * 配置文件读写：config/super-fast-boat.json。
 * 文件缺失时写默认配置；解析失败时把原文件改名为 .invalid 后重建默认配置；
 * 字段越界或为非有限数时夹紧/回落默认值并写回。
 */
public final class FastBoatConfigLoader {
	// 关闭 HTML 转义，让配置里的 =、<、> 等字符原样可读
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
	private static final String FILE_NAME = "super-fast-boat.json";

	private FastBoatConfigLoader() {
	}

	/** 读取配置文件；读一次后常驻内存，运行期间不再读文件。 */
	public static void load() {
		Path path = getConfigPath();

		if (!Files.exists(path)) {
			FastBoatConfig.set(new FastBoatConfig());
			save();
			SuperFastBoat.LOGGER.info("[Config] 已生成默认配置：{}", path);
			return;
		}

		try {
			String json = Files.readString(path);
			FastBoatConfig config = GSON.fromJson(json, FastBoatConfig.class);
			if (config == null) {
				throw new IllegalStateException("配置文件为空");
			}
			FastBoatConfig.set(config);
			validate();
			SuperFastBoat.LOGGER.info("[Config] 已加载配置：{}", path);
		} catch (Exception e) {
			SuperFastBoat.LOGGER.error("[Config] 配置读取失败，原文件将保留为 .invalid 并使用默认值", e);
			backupInvalid(path);
			FastBoatConfig.set(new FastBoatConfig());
			save();
		}
	}

	/** 校验并夹紧配置字段；有修正时写回文件。 */
	private static void validate() {
		FastBoatConfig config = FastBoatConfig.get();
		boolean changed = false;

		double maxSpeed = config.maxSpeed;
		if (!Double.isFinite(maxSpeed)) {
			maxSpeed = FastBoatConfig.DEFAULT_MAX_SPEED;
		}
		double clampedMaxSpeed = clamp(maxSpeed, FastBoatConfig.MIN_MAX_SPEED, FastBoatConfig.MAX_MAX_SPEED);
		if (clampedMaxSpeed != config.maxSpeed) {
			SuperFastBoat.LOGGER.warn("[Config] maxSpeed = {} 越界或非法，已修正为 {}", config.maxSpeed, clampedMaxSpeed);
			config.maxSpeed = clampedMaxSpeed;
			changed = true;
		}

		double stacking = config.iceRoadStacking;
		if (!Double.isFinite(stacking)) {
			stacking = FastBoatConfig.DEFAULT_ICE_ROAD_STACKING;
		}
		double clampedStacking = clamp(stacking,
				FastBoatConfig.MIN_ICE_ROAD_STACKING, FastBoatConfig.MAX_ICE_ROAD_STACKING);
		if (clampedStacking != config.iceRoadStacking) {
			SuperFastBoat.LOGGER.warn("[Config] iceRoadStacking = {} 越界或非法，已修正为 {}",
					config.iceRoadStacking, clampedStacking);
			config.iceRoadStacking = clampedStacking;
			changed = true;
		}

		if (changed) {
			save();
		}
	}

	private static double clamp(double value, double min, double max) {
		return Math.max(min, Math.min(max, value));
	}

	/** 把无法解析的配置文件改名保留，便于排查。 */
	private static void backupInvalid(Path path) {
		Path target = path.resolveSibling(FILE_NAME + ".invalid");
		try {
			Files.move(path, target, StandardCopyOption.REPLACE_EXISTING);
			SuperFastBoat.LOGGER.warn("[Config] 无效配置已移至 {}", target);
		} catch (IOException e) {
			SuperFastBoat.LOGGER.error("[Config] 移动无效配置失败：{}", path, e);
		}
	}

	/** 把当前配置单例写回磁盘。 */
	public static void save() {
		Path path = getConfigPath();
		try {
			Files.createDirectories(path.getParent());
			Files.writeString(path, GSON.toJson(FastBoatConfig.get()));
		} catch (IOException e) {
			SuperFastBoat.LOGGER.error("[Config] 保存配置失败", e);
		}
	}

	private static Path getConfigPath() {
		return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
	}
}
