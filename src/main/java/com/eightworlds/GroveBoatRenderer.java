package com.eightworlds;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.vehicle.Boat;
import org.joml.Quaternionf;

public final class GroveBoatRenderer extends EntityRenderer<Boat> {
    private final ResourceLocation texture;
    private final BoatModel model;

    public GroveBoatRenderer(EntityRendererProvider.Context context, String world) {
        super(context);
        shadowRadius = 0.8F;
        texture = EightWorlds.id("textures/entity/boat/" + world + "_oak.png");
        model = new BoatModel(context.bakeLayer(ModelLayers.createBoatModelName(Boat.Type.OAK)));
    }

    @Override public ResourceLocation getTextureLocation(Boat boat) { return texture; }

    @Override public void render(Boat boat, float yaw, float partialTick, PoseStack poses,
                                 MultiBufferSource buffers, int light) {
        poses.pushPose();
        poses.translate(0.0F, 0.375F, 0.0F);
        poses.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));
        float hurt = boat.getHurtTime() - partialTick;
        float damage = Math.max(0.0F, boat.getDamage() - partialTick);
        if (hurt > 0.0F) {
            poses.mulPose(Axis.XP.rotationDegrees(Mth.sin(hurt) * hurt * damage / 10.0F * boat.getHurtDir()));
        }
        float bubble = boat.getBubbleAngle(partialTick);
        if (!Mth.equal(bubble, 0.0F)) {
            poses.mulPose(new Quaternionf().setAngleAxis(bubble * ((float) Math.PI / 180.0F), 1.0F, 0.0F, 1.0F));
        }
        poses.scale(-1.0F, -1.0F, 1.0F);
        poses.mulPose(Axis.YP.rotationDegrees(90.0F));
        model.setupAnim(boat, partialTick, 0.0F, -0.1F, 0.0F, 0.0F);
        model.renderToBuffer(poses, buffers.getBuffer(model.renderType(texture)), light, OverlayTexture.NO_OVERLAY);
        if (!boat.isUnderWater()) {
            model.waterPatch().render(poses, buffers.getBuffer(RenderType.waterMask()), light, OverlayTexture.NO_OVERLAY);
        }
        poses.popPose();
        super.render(boat, yaw, partialTick, poses, buffers, light);
    }
}
