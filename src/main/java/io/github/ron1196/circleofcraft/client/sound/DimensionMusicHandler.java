package io.github.ron1196.circleofcraft.client.sound;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.npc.RafikiEntity;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

/**
 * Plays "Circle of Life" when the player enters the Pride Lands dimension. Tracks the previous
 * dimension on the client and triggers the song on dimension change.
 */
@Mod.EventBusSubscriber(modid = CircleOfCraftMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class DimensionMusicHandler {

    private static @Nullable ResourceKey<Level> previousDimension;
    private static @Nullable SoundInstance currentMusic;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            stopCurrentMusic(mc);
            previousDimension = null;
            return;
        }

        ResourceKey<Level> currentDimension = mc.level.dimension();
        if (previousDimension != null && previousDimension != currentDimension) {
            onDimensionChanged(mc, currentDimension);
        }
        previousDimension = currentDimension;
    }

    /** Keep a server-cued presentation audible while the viewer flies around Pride Rock. */
    @SubscribeEvent
    public static void onCeremonyMusic(PlaySoundEvent event) {
        SoundInstance sound = event.getSound();
        if (sound == null
                || sound.getSource() != SoundSource.MUSIC
                || sound.isRelative()
                || !sound.getLocation().equals(ModSoundEvents.MUSIC_CIRCLE_OF_LIFE.getId())) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.level.dimension() != Dimensions.PRIDE_LANDS_LEVEL) return;
        mc.getMusicManager().stopPlaying();
        stopCurrentMusic(mc);
        currentMusic = new PresentationMusic();
        event.setSound(currentMusic);
    }

    /** Play one continuous passage of the bundled recording. The source file stays unchanged. */
    private static final class PresentationMusic extends SimpleSoundInstance {
        private static final double CHORUS_SECONDS = 177.25;
        private static final double START_SECONDS = CHORUS_SECONDS - RafikiEntity.SCORE_LEAD_TICKS / 20.0;
        private final long cueTime = System.nanoTime();

        PresentationMusic() {
            super(
                    ModSoundEvents.MUSIC_CIRCLE_OF_LIFE.getId(),
                    SoundSource.MUSIC,
                    1,
                    1,
                    SoundInstance.createUnseededRandom(),
                    false,
                    0,
                    Attenuation.NONE,
                    0,
                    0,
                    0,
                    true);
        }

        @Override
        public CompletableFuture<AudioStream> getStream(SoundBufferLibrary library, Sound sound, boolean looping) {
            // Decode off the render thread and account for the time spent opening and seeking.
            return library.getStream(sound.getPath(), false)
                    .thenApplyAsync(stream -> {
                        try {
                            var format = stream.getFormat();
                            long skipped = 0;
                            while (true) {
                                double elapsed = (System.nanoTime() - cueTime) / 1.0e9;
                                long target = Math.round((START_SECONDS + elapsed) * format.getFrameRate())
                                        * format.getFrameSize();
                                if (skipped >= target) break;
                                ByteBuffer block = stream.read((int) Math.min(262144, target - skipped));
                                if (!block.hasRemaining()) {
                                    // A shorter resource-pack override can still play from the beginning.
                                    stream.close();
                                    return null;
                                }
                                skipped += block.remaining();
                            }
                            return fadeIn(stream);
                        } catch (IOException ex) {
                            try {
                                stream.close();
                            } catch (IOException close) {
                                ex.addSuppressed(close);
                            }
                            throw new CompletionException(ex);
                        }
                    })
                    .thenCompose(s -> s != null
                            ? CompletableFuture.completedFuture(s)
                            : library.getStream(sound.getPath(), false));
        }

        private static AudioStream fadeIn(AudioStream input) {
            return new AudioStream() {
                private long frame;

                @Override
                public javax.sound.sampled.AudioFormat getFormat() {
                    return input.getFormat();
                }

                @Override
                public void close() throws IOException {
                    input.close();
                }

                @Override
                public ByteBuffer read(int count) throws IOException {
                    ByteBuffer pcm = input.read(count);
                    var format = getFormat();
                    long fadeFrames = Math.round(format.getFrameRate() * 1.5);
                    if (frame < fadeFrames && format.getSampleSizeInBits() == 16) {
                        var samples =
                                pcm.duplicate().order(ByteOrder.nativeOrder()).asShortBuffer();
                        for (int i = 0; i < samples.limit() && frame < fadeFrames; frame++) {
                            double gain = (double) frame / fadeFrames;
                            for (int ch = 0; ch < format.getChannels() && i < samples.limit(); ch++, i++)
                                samples.put(i, (short) (samples.get(i) * gain));
                        }
                    }
                    return pcm;
                }
            };
        }
    }

    private static void onDimensionChanged(Minecraft mc, ResourceKey<Level> newDimension) {
        stopCurrentMusic(mc);
        if (newDimension == Dimensions.PRIDE_LANDS_LEVEL) {
            currentMusic = SimpleSoundInstance.forMusic(ModSoundEvents.MUSIC_CIRCLE_OF_LIFE.get());
            mc.getSoundManager().play(currentMusic);
        }
    }

    private static void stopCurrentMusic(Minecraft mc) {
        if (currentMusic != null) {
            mc.getSoundManager().stop(currentMusic);
            currentMusic = null;
        }
    }
}
