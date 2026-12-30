package me.kurisu.passableleaves.enchantment;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class PassableLeavesEnchantments {
    public static final RegistryKey<Enchantment> LEAVES_WALKER = key("leaves_walker");
    public static final RegistryKey<Enchantment> LEAVES_STRIDER = key("leaves_strider");

    private static RegistryKey<Enchantment> key(String path) {
        return RegistryKey.of(RegistryKeys.ENCHANTMENT, Identifier.of("passableleaves", path));
    }

    public static int level(RegistryKey<Enchantment> key, LivingEntity entity) {
        return entity.getWorld().getRegistryManager().get(RegistryKeys.ENCHANTMENT)
            .getEntry(key).map(entry -> EnchantmentHelper.getEquipmentLevel(entry, entity)).orElse(0);
    }
}
