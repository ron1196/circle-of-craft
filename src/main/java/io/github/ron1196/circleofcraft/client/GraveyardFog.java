package io.github.ron1196.circleofcraft.client;

import com.mojang.blaze3d.shaders.FogShape;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.event.CommonEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Thickens the fog in the Elephant Graveyard. Biome files can set the fog colour but not its distance. */
@EventBusSubscriber(modid = CircleOfCraftMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public class GraveyardFog {

    private static final float FOG_START = 4.0F;
    private static final float FOG_END = 72.0F;
    private static final float CHANGE_PER_TICK = 0.02F;

    private static float previousDensity;
    private static float density;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            previousDensity = 0.0F;
            density = 0.0F;
            return;
        }
        if (minecraft.isPaused()) return;

        BlockPos camera = minecraft.gameRenderer.getMainCamera().getBlockPosition();
        boolean inGraveyard = minecraft.level.getBiome(camera).is(CommonEvents.ELEPHANT_GRAVEYARD);
        previousDensity = density;
        density = Mth.approach(density, inGraveyard ? 1.0F : 0.0F, CHANGE_PER_TICK);
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        float strength = Mth.lerp((float) event.getPartialTick(), previousDensity, density);
        if (strength <= 0.0F || event.getMode() != FogRenderer.FogMode.FOG_TERRAIN || event.getType() != FogType.NONE) {
            return;
        }
        float near = event.getNearPlaneDistance();
        float far = event.getFarPlaneDistance();
        event.setNearPlaneDistance(Mth.lerp(strength, near, Math.min(near, FOG_START)));
        event.setFarPlaneDistance(Mth.lerp(strength, far, Math.min(far, FOG_END)));
        event.setFogShape(FogShape.SPHERE);
        // NeoForge only applies the changed distances when the event is cancelled.
        event.setCanceled(true);
    }
}
