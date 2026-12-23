package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class ZiraModel extends EntityModel<Mob> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart[] boxes;

    public ZiraModel(ModelPart bakedRoot) {
        root = bakedRoot.getChild("root");
        ModelPart body = root.getChild("body");
        head = body.getChild("head");
        boxes = new ModelPart[LIBRARY.names.length];
        for (int i = 0; i < boxes.length; i++) {
            String parent = LIBRARY.parents[i];
            ModelPart joint = parent.equals("body") ? body : body.getChild(parent);
            boxes[i] = joint.getChild(LIBRARY.names[i]);
        }
    }

    private static PartDefinition joint(PartDefinition parent, String name, float x, float y, float z) {
        return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, z));
    }

    private static void box(
            PartDefinition parent,
            String name,
            int u,
            int v,
            float x,
            float y,
            float z,
            int width,
            int height,
            int depth,
            float pitch,
            float yaw,
            float roll) {
        CubeListBuilder shape = CubeListBuilder.create()
                .texOffs(u, v)
                .addBox(-width / 2.0F, -height / 2.0F, -depth / 2.0F, width, height, depth);
        parent.addOrReplaceChild(name, shape, PartPose.offsetAndRotation(x, y, z, pitch, yaw, roll));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = joint(mesh.getRoot(), "root", 0F, 24F, 0F);
        PartDefinition body = joint(root, "body", 0F, -14F, 0F);
        box(body, "ribs", 1, 1, 0F, 0.46F, -1.73F, 8, 8, 14, 0F, 0F, 0F);
        box(body, "loin", 47, 1, 0.025F, -0.95F, 6.58F, 7, 6, 10, -0.0349066F, 0F, 0F);
        box(body, "rump", 1, 42, -0.018F, -0.84F, 11.22F, 8, 7, 7, 0.0698132F, 0F, 0F);
        box(body, "chest", 83, 1, 0.046F, -0.61F, -6.78F, 8, 9, 6, -0.1047198F, 0F, 0F);
        box(body, "withers", 69, 42, -0.03F, -3.51F, -5.72F, 6, 4, 7, -0.1570796F, 0F, 0F);
        box(body, "neck", 1, 25, 0F, -4.28F, -10.29F, 6, 6, 9, -0.5585054F, 0F, 0F);
        PartDefinition head = joint(body, "head", 0F, -4.55F, -11.35F);
        box(head, "throat", 97, 42, 0.04F, -0.77F, -1.53F, 6, 5, 6, -0.2617994F, 0F, 0F);
        box(head, "skull", 33, 25, 0F, -2.74F, -3.92F, 10, 7, 8, 0F, 0F, 0F);
        box(head, "cheek_r", 29, 58, -3.54F, -0.76F, -2.87F, 3, 3, 6, 0.1396263F, -0.122173F, -0.0698132F);
        box(head, "cheek_l", 49, 58, 3.54F, -0.76F, -2.87F, 3, 3, 6, 0.1396263F, 0.122173F, 0.0698132F);
        box(head, "bridge", 1, 71, 0.025F, -2.05F, -8.02F, 4, 3, 5, 0.1745329F, 0F, 0F);
        box(head, "jaw", 69, 58, -0.035F, 0.64F, -7.59F, 6, 2, 7, 0.0698132F, 0F, 0F);
        box(head, "lip", 31, 71, 0.028F, -0.01F, -8.54F, 6, 1, 6, 0.0523599F, 0F, 0F);
        box(head, "muzzle_r", 57, 71, -1.49F, -0.7F, -9.08F, 3, 2, 5, 0.0872665F, -0.0698132F, 0F);
        box(head, "muzzle_l", 75, 71, 1.49F, -0.7F, -9.08F, 3, 2, 5, 0.0872665F, 0.0698132F, 0F);
        box(head, "nose", 7, 90, 0F, -1.63F, -10.99F, 4, 2, 2, 0.1396263F, 0F, 0F);
        box(head, "ear_l", 21, 81, 4.23F, -6.23F, -1.37F, 3, 4, 2, 0.122173F, -0.1570796F, -0.2268928F);
        box(head, "ear_r_base", 119, 81, -4.13F, -5.81F, -1.38F, 2, 3, 2, 0.122173F, 0.1570796F, 0.2268928F);
        box(head, "ear_r_rim", 21, 90, -4.65F, -7.17F, -1.19F, 3, 2, 2, 0.122173F, 0.1570796F, 0.2268928F);
        PartDefinition tail = joint(body, "tail", 0F, -1.9F, 13.3F);
        box(tail, "tail_1", 11, 81, 0.15F, 1.085F, 1.555F, 2, 5, 2, 0.9149557F, 0F, -0.1325515F);
        box(tail, "tail_2", 21, 71, 0.475F, 4.225F, 4.54F, 2, 6, 2, 0.6413019F, 0F, -0.0866313F);
        box(tail, "tail_3", 97, 81, 1.035F, 7.64F, 7.78F, 1, 5, 1, 0.8725526F, 0F, -0.2683662F);
        box(tail, "tail_4", 103, 81, 1.9F, 9.59F, 11.44F, 1, 5, 1, 1.2091896F, 0F, -0.7175413F);
        box(tail, "tail_5", 1, 90, 2.82F, 9.645F, 14.68F, 1, 4, 1, 1.1027081F, 0F, -2.4149503F);
        box(tail, "tail_6", 109, 81, 3.36F, 8.245F, 16.925F, 2, 4, 2, 0.7986685F, 0F, -3.0315419F);
        box(tail, "tail_7", 33, 90, 3.435F, 6.705F, 18.165F, 1, 2, 1, 0.4474738F, 0F, 3.1022429F);
        PartDefinition forer = joint(body, "forer", -3.37F, -2.01F, -6.5F);
        box(forer, "forer_shoulder", 33, 42, 0F, 1.71F, 0.25F, 3, 9, 5, 0.1385797F, 0F, -0F);
        box(forer, "forer_forearm", 97, 58, -0.06F, 7.58F, -0.05F, 3, 6, 3, -0.2242982F, 0F, -0F);
        box(forer, "forer_ankle", 93, 71, 0F, 12.05F, -0.825F, 2, 5, 2, -0.0779666F, 0F, -0F);
        box(forer, "forer_paw", 33, 81, 0F, 15.01F, -1.46F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -3.16F, -2.01F, 10.63F);
        box(hindr, "hindr_haunch", 71, 25, 0F, 1.995F, -0.635F, 4, 9, 6, -0.2600313F, 0F, -0F);
        box(hindr, "hindr_gaskin", 1, 58, 0F, 7.93F, 0.295F, 3, 8, 3, 0.7193702F, 0F, -0F);
        box(hindr, "hindr_hock", 103, 71, 0F, 12.265F, 2.22F, 2, 5, 2, -0.1771514F, 0F, -0F);
        box(hindr, "hindr_paw", 49, 81, 0F, 15.01F, 1.3F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition forel = joint(body, "forel", 3.37F, -2.01F, -6.5F);
        box(forel, "forel_shoulder", 51, 42, 0F, 1.71F, 0.25F, 3, 9, 5, 0.1385797F, 0F, -0F);
        box(forel, "forel_forearm", 111, 58, 0.06F, 7.58F, 0.45F, 3, 6, 3, -0.0380045F, 0F, -0F);
        box(forel, "forel_ankle", 113, 71, 0F, 12.05F, 0.175F, 2, 5, 2, -0.0779666F, 0F, -0F);
        box(forel, "forel_paw", 65, 81, 0F, 15.01F, -0.46F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 3.16F, -2.01F, 10.63F);
        box(hindl, "hindl_haunch", 93, 25, 0F, 1.995F, -0.635F, 4, 9, 6, -0.2600313F, 0F, -0F);
        box(hindl, "hindl_gaskin", 15, 58, 0F, 7.93F, -0.395F, 3, 7, 3, 0.5496294F, 0F, -0F);
        box(hindl, "hindl_hock", 1, 81, 0F, 12.265F, 0.84F, 2, 5, 2, -0.1771514F, 0F, -0F);
        box(hindl, "hindl_paw", 81, 81, 0F, 15.01F, -0.08F, 3, 2, 4, 0F, 0F, 0F);
        return LayerDefinition.create(mesh, 128, 128);
    }

    private record Clip(int ticks, boolean loop, float[] keys) {}

    private record Library(String[] parents, String[] names, Map<String, Clip> clips) {}

    private static final Library LIBRARY = load();

    private static Library load() {
        var stream = ZiraModel.class.getResourceAsStream("/assets/circleofcraft/animations/zira.anim");
        if (stream == null) throw new IllegalStateException("Missing Zira animation data");
        try (var in = new DataInputStream(new BufferedInputStream(stream))) {
            if (in.readInt() != 0x5A495232) throw new IOException("Unknown Zira animation format");
            int count = in.readUnsignedShort();
            int length = in.readUnsignedShort();
            if (count != 42 || length != 10) throw new IOException("Unexpected Zira asset counts");
            String[] parents = new String[count];
            String[] names = new String[count];
            for (int i = 0; i < count; i++) {
                parents[i] = in.readUTF();
                names[i] = in.readUTF();
            }
            Map<String, Clip> clips = new HashMap<>();
            for (int i = 0; i < length; i++) {
                String name = in.readUTF();
                int ticks = in.readUnsignedShort();
                boolean loop = in.readBoolean();
                if (ticks < 1 || ticks > 200) throw new IOException("Invalid length for " + name);
                float[] keys = new float[(ticks + 1) * count * 6];
                for (int k = 0; k < keys.length; k++) keys[k] = in.readFloat();
                clips.put(name, new Clip(ticks, loop, keys));
            }
            if (in.read() != -1) throw new IOException("Trailing Zira animation data");
            return new Library(parents, names, clips);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static float angle(float from, float to, float weight) {
        float difference = to - from;
        if (difference > Mth.PI) difference -= Mth.TWO_PI;
        if (difference < -Mth.PI) difference += Mth.TWO_PI;
        return from + difference * weight;
    }

    public void play(String name, float tick) {
        Clip clip = LIBRARY.clips.get(name);
        float time = clip.loop ? Math.max(0F, tick) % clip.ticks : Mth.clamp(tick, 0F, clip.ticks);
        int frame = Math.min((int) time, clip.ticks - 1);
        float fraction = time - frame;
        float[] keys = clip.keys;
        int stride = boxes.length * 6;
        for (int i = 0; i < boxes.length; i++) {
            int a = frame * stride + i * 6;
            int b = a + stride;
            ModelPart part = boxes[i];
            part.setPos(
                    Mth.lerp(fraction, keys[a], keys[b]),
                    Mth.lerp(fraction, keys[a + 1], keys[b + 1]),
                    Mth.lerp(fraction, keys[a + 2], keys[b + 2]));
            part.setRotation(
                    angle(keys[a + 3], keys[b + 3], fraction),
                    angle(keys[a + 4], keys[b + 4], fraction),
                    angle(keys[a + 5], keys[b + 5], fraction));
        }
    }

    @Override
    public void setupAnim(@NotNull Mob entity, float swing, float amount, float age, float yaw, float pitch) {
        ZiraEntity zira = (ZiraEntity) entity;
        head.setRotation(0F, 0F, 0F);
        float partial = Mth.clamp(age - zira.tickCount, 0F, 1F);
        if (zira.deathTime > 0) {
            play("death", zira.deathTime + partial);
            return;
        }
        if (zira.isPassenger()) {
            play("riding", age);
        } else if (age - zira.roarStart() < 40F) {
            play("rage_roar", age - zira.roarStart());
            return;
        } else if (zira.hurtTime > 4) {
            play("hurt", 10 - zira.hurtTime + partial);
        } else if (age - zira.swipeStart() < 12F) {
            play("attack", age - zira.swipeStart());
        } else if (age - zira.talkStart() < 40F) {
            play("talking", age - zira.talkStart());
        } else if (amount > 0.045F) {
            // WalkAnimationState accumulates about four swing units per block.
            boolean running = amount > 0.62F || (zira.isHostile() && amount > 0.28F);
            play(running ? "run" : "walk", swing * (running ? 2.152F : 10.08F));
        } else {
            play(zira.isHostile() ? "combat_idle" : "idle", age);
        }
        head.yRot = Mth.clamp(yaw, -30F, 30F) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(pitch, -14F, 16F) * Mth.DEG_TO_RAD;
    }

    @Override
    public void renderToBuffer(
            @NotNull PoseStack stack,
            @NotNull VertexConsumer buffer,
            int light,
            int overlay,
            float red,
            float green,
            float blue,
            float alpha) {
        root.render(stack, buffer, light, overlay, red, green, blue, alpha);
    }
}
