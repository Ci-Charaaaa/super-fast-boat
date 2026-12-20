package com.chara;

import com.chara.compat.SomeInterestingCompat;
import com.chara.config.FastBoatConfigLoader;
import com.chara.registry.ModEntityTypes;
import com.chara.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 模组主入口：按顺序加载配置、注册实体类型与物品，最后接入 some-interesting 升锻台兼容层。
 */
public class SuperFastBoat implements ModInitializer {
	/** 模组命名空间，同时用于资源标识符与日志名。 */
	public static final String MOD_ID = "super-fast-boat";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// 1. 配置（先于一切逻辑，速度计算每 tick 读取静态单例）
		FastBoatConfigLoader.load();
		// 2. 实体类型（物品的 spawns 需要实体类型实例）
		ModEntityTypes.initialize();
		// 3. 物品与创造模式标签页
		ModItems.initialize();
		// 4. 彩蛋兼容层：必须放在 ModItems 之后（按物品实例注册配方）
		if (FabricLoader.getInstance().isModLoaded("some-interesting")) {
			try {
				// 只有装了 some-interesting 才加载兼容类，避免未安装时触发类加载失败
				SomeInterestingCompat.register();
			} catch (Throwable t) {
				// 兼容层的任何异常都不能影响主模组启动
				LOGGER.warn("[compat] 升锻台配方注册失败，已跳过", t);
			}
		}
	}

	/** 构造本模组命名空间下的资源标识符，例如 {@code super-fast-boat:fast_boat_ice}。 */
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
