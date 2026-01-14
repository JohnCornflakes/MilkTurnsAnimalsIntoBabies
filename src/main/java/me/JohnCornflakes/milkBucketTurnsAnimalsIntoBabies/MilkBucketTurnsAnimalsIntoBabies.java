package me.JohnCornflakes.milkBucketTurnsAnimalsIntoBabies;

import me.JohnCornflakes.milkBucketTurnsAnimalsIntoBabies.Listeners.AttackListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class MilkBucketTurnsAnimalsIntoBabies extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new AttackListener(this), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
