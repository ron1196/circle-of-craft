package io.github.ron1196.circleofcraft.entity;

import io.github.ron1196.circleofcraft.registry.BlockEntityTypes;
import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/** Stable save IDs. The original three coats and skeletal head occupy IDs 0 through 3. */
public enum HyenaAppearance {
    ASH_ALERT(0, "generic_hyena_ash_alert"),
    ASH_SQUINT(4, "generic_hyena_ash_squint"),
    ASH_GRIN(5, "generic_hyena_ash_grin"),
    ASH_WARY(6, "generic_hyena_ash_wary"),
    SAND_ALERT(1, "generic_hyena_sand_alert"),
    SAND_SQUINT(7, "generic_hyena_sand_squint"),
    SAND_GRIN(8, "generic_hyena_sand_grin"),
    SAND_WARY(9, "generic_hyena_sand_wary"),
    UMBER_ALERT(2, "generic_hyena_umber_alert"),
    UMBER_SQUINT(10, "generic_hyena_umber_squint"),
    UMBER_GRIN(11, "generic_hyena_umber_grin"),
    UMBER_WARY(12, "generic_hyena_umber_wary"),
    IVORY(3, "skeletal_hyena_ivory"),
    OCHRE(13, "skeletal_hyena_ochre"),
    FROST(14, "skeletal_hyena_frost"),
    CINDER(15, "skeletal_hyena_cinder");

    private static final HyenaAppearance[] BY_ID = new HyenaAppearance[values().length];
    private static final HyenaAppearance[][] COATS = {
        {ASH_ALERT, ASH_SQUINT, ASH_GRIN, ASH_WARY},
        {SAND_ALERT, SAND_SQUINT, SAND_GRIN, SAND_WARY},
        {UMBER_ALERT, UMBER_SQUINT, UMBER_GRIN, UMBER_WARY}
    };
    private static final HyenaAppearance[] SKULLS = {IVORY, OCHRE, FROST, CINDER};
    public static final HyenaAppearance[] ITEM_TYPES = {ASH_ALERT, SAND_ALERT, UMBER_ALERT, IVORY, OCHRE, FROST, CINDER
    };

    static {
        for (HyenaAppearance appearance : values()) BY_ID[appearance.id] = appearance;
    }

    public final int id;
    public final String texture;

    HyenaAppearance(int id, String texture) {
        this.id = id;
        this.texture = texture;
    }

    public boolean isSkeletal() {
        return this == IVORY || id >= OCHRE.id;
    }

    public int coatIndex() {
        for (int i = 0; i < COATS.length; i++) {
            for (HyenaAppearance face : COATS[i]) {
                if (face == this) return i;
            }
        }
        return -1;
    }

    public HyenaAppearance baseType() {
        int coat = coatIndex();
        return coat >= 0 ? COATS[coat][0] : this;
    }

    public HyenaAppearance randomFace(RandomSource random) {
        int coat = coatIndex();
        if (coat < 0) return this;
        HyenaAppearance[] faces = COATS[coat];
        return faces[random.nextInt(faces.length)];
    }

    public String itemTranslationKey() {
        return switch (baseType()) {
            case ASH_ALERT -> "block.circleofcraft.hyena_head.ash";
            case SAND_ALERT -> "block.circleofcraft.hyena_head.sand";
            case UMBER_ALERT -> "block.circleofcraft.hyena_head.umber";
            default -> "block.circleofcraft.hyena_head." + texture;
        };
    }

    public static HyenaAppearance byId(int id) {
        return id >= 0 && id < BY_ID.length ? BY_ID[id] : ASH_ALERT;
    }

    public static HyenaAppearance living(int coat, UUID uuid) {
        HyenaAppearance[] faces = COATS[coat >= 0 && coat < COATS.length ? coat : 0];
        return faces[Math.floorMod(uuid.hashCode(), faces.length)];
    }

    public static HyenaAppearance skeletal(UUID uuid) {
        return SKULLS[Math.floorMod(uuid.hashCode(), SKULLS.length)];
    }

    public static HyenaAppearance fromStack(ItemStack stack) {
        CustomData data = stack.getOrDefault(DataComponents.BLOCK_ENTITY_DATA, CustomData.EMPTY);
        return byId(data.copyTag().getInt("HyenaType"));
    }

    public ItemStack applyTo(ItemStack stack) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("HyenaType", id);
        BlockItem.setBlockEntityData(stack, BlockEntityTypes.HYENA_HEAD.get(), tag);
        return stack;
    }
}
