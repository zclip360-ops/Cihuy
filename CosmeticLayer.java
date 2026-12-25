package com.example.topi;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class CosmeticLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final Map<String, ModelPart> cache = new HashMap<>();

    public CosmeticLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    private ModelPart part(Cosmetics.Box box, boolean mirror) {
        return cache.computeIfAbsent(box + ":" + mirror, key -> {
            float x = mirror ? -box.x() - box.w() : box.x();
            MeshDefinition mesh = new MeshDefinition();
            mesh.getRoot().addOrReplaceChild("box", CubeListBuilder.create().texOffs(0, 0)
                    .addBox(x, box.y(), box.z(), box.w(), box.h(), box.d()), PartPose.ZERO);
            return LayerDefinition.create(mesh, 64, 64).bakeRoot().getChild("box");
        });
    }

    private void draw(Cosmetics.Item item, boolean mirror, PoseStack pose,
                      SubmitNodeCollector collector, int light) {
        for (Cosmetics.Box box : item.boxes()) {
            Identifier texture = Identifier.fromNamespaceAndPath("topi",
                    "textures/entity/" + box.color() + ".png");
            collector.submitModelPart(part(box, mirror), pose,
                    RenderTypes.entityCutoutNoCull(texture), light, OverlayTexture.NO_OVERLAY, null);
        }
    }

    @Override
    public void submit(PoseStack pose, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        // hanya tampil di karakter sendiri
        var player = Minecraft.getInstance().player;
        if (state.isInvisible || player == null || state.id != player.getId()) return;

        pose.pushPose();
        getParentModel().root().translateAndRotate(pose);

        pose.pushPose();
        getParentModel().head.translateAndRotate(pose);
        draw(Cosmetics.HATS.get(Cosmetics.hat), false, pose, collector, light);
        pose.popPose();

        getParentModel().body.translateAndRotate(pose);
        float flap = 0.45F + (float) Math.sin(state.ageInTicks * 0.12F) * 0.25F;
        for (int side : new int[] {1, -1}) {
            pose.pushPose();
            pose.translate(side / 16.0F, 3 / 16.0F, 2.2F / 16.0F);
            pose.mulPose(Axis.YP.rotation(-side * flap));
            draw(Cosmetics.WINGS.get(Cosmetics.wing), side < 0, pose, collector, light);
            pose.popPose();
        }
        pose.popPose();
    }
}
