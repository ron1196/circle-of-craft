package io.github.ron1196.circleofcraft.entity.npc;

/** Per-entity animation events. Only the server broadcasts a gesture. */
public interface PumbaaGesture {
    byte ATTACK = 81;
    byte JUMP = 82;
    byte EAT_BUGS = 83;
    byte FART = 84;
    byte COOK_BOX = 85;
    byte TALK = 86;
    byte LAUGH = 87;
    byte SLEEP = 88;
    byte WAKE = 89;

    byte pumbaaGesture();

    int pumbaaGestureTick();
}
