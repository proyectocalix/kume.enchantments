package cl.proyectocalix.kume;

import org.bukkit.plugin.java.JavaPlugin;

public final class KumeEnchantmentsPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        saveResource("rarities.yml", false);
        getLogger().info("Küme Enchantments v0.1.0-alpha iniciado correctamente.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Küme Enchantments deshabilitado.");
    }
}
