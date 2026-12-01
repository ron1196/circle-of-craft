package io.github.ron1196.circleofcraft.item;

import io.github.ron1196.circleofcraft.client.model.AmuletModel;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

public class AmuletItem extends ArmorItem {

    public AmuletItem(ArmorMaterial material, Properties properties) {
        super(material, Type.CHESTPLATE, properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private AmuletModel model;

            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(
                    LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
                if (this.model == null) {
                    this.model = new AmuletModel(
                            Minecraft.getInstance().getEntityModels().bakeLayer(ClientEvents.AMULET_LAYER));
                }
                return this.model;
            }
        });
    }
}
