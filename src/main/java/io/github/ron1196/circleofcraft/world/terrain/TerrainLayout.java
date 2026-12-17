package io.github.ron1196.circleofcraft.world.terrain;

public enum TerrainLayout {
    PRIDE_LANDS("pride_lands"),
    OUTLANDS("outlands"),
    UPENDI("upendi");

    public final String id;

    TerrainLayout(String id) {
        this.id = id;
    }

    public static TerrainLayout byId(String id) {
        for (TerrainLayout layout : values()) {
            if (layout.id.equals(id)) {
                return layout;
            }
        }
        throw new IllegalArgumentException("Unknown terrain layout: " + id);
    }
}
