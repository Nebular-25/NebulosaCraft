package net.nebular.nebulosacraft.keymapping;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.nebular.nebulosacraft.NebulosaCraft;

public class ModKeyMappings {
    public static final KeyMapping LEVABO_ABILITY_KEYMAPPING = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.nebulosa-craft.levabo_ability",
                    InputConstants.KEY_L,
                    KeyMapping.Category.MISC));


    public static void register() {
        NebulosaCraft.LOGGER.info("Registering ModKeyMappings for " + NebulosaCraft.MOD_ID);
    }
}
