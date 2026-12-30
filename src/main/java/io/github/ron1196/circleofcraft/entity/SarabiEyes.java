package io.github.ron1196.circleofcraft.entity;

import java.util.Random;

/**
 * Per-entity eyelid state controller for Sarabi. Keep one instance per entity seeded from its UUID,
 * call {@link #tick(String, int)} once per entity tick with the active clip short name and elapsed
 * ticks, and resolve {@link #texture()} in the model/renderer.
 */
public final class SarabiEyes {
    private final Random random;
    private int delay;
    private int blink;
    private int state;

    public SarabiEyes(long seed) {
        this.random = new Random(seed);
        reset();
    }

    private void reset() {
        this.delay = 52 + this.random.nextInt(89);
        this.blink = 0;
    }

    public void tick(String name, int elapsed) {
        String track =
                switch (name) {
                    case "stand_to_sit" -> "00000000000000122210000000";
                    case "sit" -> "0000000000000000000000000000000000000000001222100000000000000000000000";
                    case "lie" -> "000000000000000000000000000000000000122210000000000000000000000000000000";
                    case "doze" -> "0000000000000000001122222222222222";
                    case "sleep" -> "2222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222222";
                    case "wake" -> "22222211100000000000000000";
                    case "rise" -> "000001222100000000000000000000";
                    case "look_around" -> "0000000000000000000000000000000000122210000000000000000000000000000000000000";
                    case "blink" -> "01222100";
                    case "regal_stance" -> "0000000000000000000000000000000000000000000000001222100000000000000000000000000000";
                    case "nuzzle" -> "000000000000000001222222222222100000000000000000";
                    case "grooming" -> "00000000000000000000000000012222222100000000000122222221000000000000000000000000";
                    case "sorrow" -> "0000000000000000000000000001222222222222100000000000000000000000000000000";
                    case "talking" -> "0000000000000000000000000000000000000001222100000000000000000000";
                    default -> "0";
                };
        boolean loop =
                switch (name) {
                    case "sleep", "sit", "lie", "talking", "regal_stance" -> true;
                    default -> false;
                };
        int t = Math.max(0, elapsed);
        this.state = track.charAt(loop ? t % track.length() : Math.min(t, track.length() - 1)) - '0';
        if (name.equals("doze") && elapsed >= 34) {
            this.state = 2;
        }
        if (!name.equals("idle") && !name.equals("walk")) {
            this.blink = 0;
            return;
        }
        if (this.blink == 0 && --this.delay <= 0) {
            this.blink = 5;
        }
        if (this.blink > 0) {
            this.state = (this.blink == 5 || this.blink == 1) ? 1 : 2;
            if (--this.blink == 0) {
                reset();
            }
        }
    }

    public String texture() {
        return "circleofcraft:textures/entity/sarabi"
                + (this.state == 2 ? "_closed" : this.state == 1 ? "_half" : "")
                + ".png";
    }
}
