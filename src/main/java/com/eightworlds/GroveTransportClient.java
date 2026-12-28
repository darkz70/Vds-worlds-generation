package com.eightworlds;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class GroveTransportClient {
    public static void init() {
        for (int i = 0; i < Worlds.count(); i++) {
            String world = Worlds.IDS[i];
            EntityRendererRegistry.register(GroveTransport.BOAT_TYPES.get(i),
                    context -> new GroveBoatRenderer(context, world));
        }
    }

    private GroveTransportClient() {}
}
