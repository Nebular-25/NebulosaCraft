package net.nebular.nebulosacraft.item;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.tags.ModTags;

public class ModArmorMaterial {
    public static ResourceKey<? extends Registry<EquipmentAsset>> REGISTER_KEY =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static ResourceKey<EquipmentAsset> ECHORITE_KEY = ResourceKey.create(REGISTER_KEY, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "echorite"));

    public static final ArmorMaterial ECHORITE_ARMOR_MATERIAL = new ArmorMaterial(45,
            ArmorMaterials
                    .makeDefense(4, 7, 9, 4, 23), 20, SoundEvents.ARMOR_EQUIP_NETHERITE,
            4.0F, 0.2F, ModTags.Items.ECHORITE_REPAIR, ECHORITE_KEY);
}

