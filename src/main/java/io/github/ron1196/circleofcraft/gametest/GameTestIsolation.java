package io.github.ron1196.circleofcraft.gametest;

import com.google.common.collect.Lists;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.gametest.framework.GameTestServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterGameTestsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Keeps game tests independent of machine speed and of the tests that ran before them. */
@Mod.EventBusSubscriber(modid = CircleOfCraftMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class GameTestIsolation {

    private static final long CHUNK_WAIT_LIMIT_NANOS = TimeUnit.SECONDS.toNanos(60);
    private static final long CHUNK_POLL_NANOS = TimeUnit.MICROSECONDS.toNanos(100);

    private GameTestIsolation() {}

    @SubscribeEvent
    public static void onRegisterGameTests(RegisterGameTestsEvent event) {
        MinecraftForge.EVENT_BUS.addListener(GameTestIsolation::applyVanillaTestRules);
        MinecraftForge.EVENT_BUS.addListener(GameTestIsolation::finishLoadingArenaChunks);
    }

    /** Vanilla turns these off for game tests, but Forge starts its game test server with the normal rules. */
    private static void applyVanillaTestRules(ServerStartedEvent event) {
        if (event.getServer() instanceof GameTestServer server) {
            GameRules rules = server.getGameRules();
            rules.getRule(GameRules.RULE_DOMOBSPAWNING).set(false, server);
            rules.getRule(GameRules.RULE_WEATHER_CYCLE).set(false, server);
        }
    }

    /**
     * The server only runs chunk work in the time left over from a tick, so a slow machine starts tests while arena
     * chunks are still loading. Entities there do not tick, and entity searches do not find them. Arenas are created
     * one tick before their tests start, so waiting here covers every batch.
     */
    private static void finishLoadingArenaChunks(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.START || !(event.getServer() instanceof GameTestServer server)) {
            return;
        }
        ServerLevel level = server.overworld();
        long start = System.nanoTime();
        while (!arenaChunksAreTicking(level)) {
            if (System.nanoTime() - start > CHUNK_WAIT_LIMIT_NANOS) {
                throw new IllegalStateException("Game test arena chunks did not finish loading");
            }
            if (!level.getChunkSource().pollTask()) {
                LockSupport.parkNanos(CHUNK_POLL_NANOS);
            }
        }
    }

    private static boolean arenaChunksAreTicking(ServerLevel level) {
        return level.getForcedChunks()
                .longStream()
                .allMatch(chunk -> level.isPositionEntityTicking(new ChunkPos(chunk).getWorldPosition()));
    }

    /**
     * Finished tests leave their entities alive. Call this from a {@code @BeforeBatch} method when a test would react
     * to animals, food or enemies from another arena, and give that test a batch of its own.
     */
    public static void discardLeftoverEntities(ServerLevel level) {
        for (Entity entity : Lists.newArrayList(level.getAllEntities())) {
            if (!(entity instanceof Player)) {
                entity.discard();
            }
        }
    }
}
