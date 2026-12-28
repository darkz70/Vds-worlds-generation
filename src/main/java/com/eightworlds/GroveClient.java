package com.eightworlds;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public final class GroveClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        GroveTransportClient.init();
        for (var group : GroveBlocks.BLOCKS) {
            BlockRenderLayerMap.INSTANCE.putBlock(group[6], RenderType.cutoutMipped());
            BlockRenderLayerMap.INSTANCE.putBlock(group[12], RenderType.cutout());
            BlockRenderLayerMap.INSTANCE.putBlock(group[13], RenderType.cutout());
        }
    }
}
