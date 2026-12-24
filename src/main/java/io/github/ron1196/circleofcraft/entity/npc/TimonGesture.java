package io.github.ron1196.circleofcraft.entity.npc;

/** Implement on the NPC to forward server interaction events to the client model. */
public interface TimonGesture {
    byte TALK = 81;
    byte TRADE = 82;
    byte LOOK_AROUND = 83;
    byte EAT_BUG = 84;
    byte DIG = 85;
    byte SCARED = 86;
    byte LAUGH = 87;
    byte SHRUG = 88;
    byte SWIM = 89;
    byte JUMP = 90;
    byte FALL_LAND = 91;
    byte SIT = 92;

    byte timonGesture();

    int timonGestureTick();
}
