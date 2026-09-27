package net.nebular.survivalmod.item;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.nebular.survivalmod.SurvivalMod;
import net.nebular.survivalmod.tags.ModTags;

public class ModArmorMaterial {
    public static ResourceKey<? extends Registry<EquipmentAsset>> REGISTER_KEY =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static ResourceKey<EquipmentAsset> ENDER_DRAGON_KEY = ResourceKey.create(REGISTER_KEY, Identifier.fromNamespaceAndPath(SurvivalMod.MOD_ID, "ender_dragon"));

    public static final ArmorMaterial ENDER_DRAGON_ARMOR_MATERIAL = new ArmorMaterial(40,
            ArmorMaterials.makeDefense(3, 6, 8, 3, 19), 20, SoundEvents.ARMOR_EQUIP_ELYTRA, 3.0F, 0.2F, ModTags.Items.ENDER_DRAGON_ARMOR_REPAIR, ENDER_DRAGON_KEY);
}
