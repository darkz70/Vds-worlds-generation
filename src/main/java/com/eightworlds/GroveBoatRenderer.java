package com.eightworlds;

import com.mojang.datafixers.util.Pair;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

public final class GroveBoatRenderer extends BoatRenderer {
    private final ResourceLocation texture;

    public GroveBoatRenderer(EntityRendererProvider.Context context, String world) {
        super(context, false);
        texture = EightWorlds.id("textures/entity/boat/" + world + "_oak.png");
    }

    @Override public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
        return Pair.of(texture, super.getModelWithLocation(boat).getSecond());
    }

    @Override public ResourceLocation getTextureLocation(Boat boat) { return texture; }
}
