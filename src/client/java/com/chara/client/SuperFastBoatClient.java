package com.chara.client;

import net.fabricmc.api.ClientModInitializer;

/**
 * 客户端入口：先注册模型层，再注册实体渲染器。
 */
public class SuperFastBoatClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// 必须先注册模型层，渲染器创建时会 bake 对应的模型层
		ModModelLayers.register();
		FastBoatRenderers.register();
	}
}
