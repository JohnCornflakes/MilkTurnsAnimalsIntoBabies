package me.JohnCornflakes.milkBucketTurnsAnimalsIntoBabies.Listeners;

import me.JohnCornflakes.milkBucketTurnsAnimalsIntoBabies.MilkBucketTurnsAnimalsIntoBabies;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;



public class AttackListener implements Listener {
    private final MilkBucketTurnsAnimalsIntoBabies plugin;

    public AttackListener(MilkBucketTurnsAnimalsIntoBabies plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {

        Entity ent = event.getDamager();
        Entity entTarget = event.getEntity();

        if (!(ent instanceof Player)) {
            return;
        }

        if (!(entTarget instanceof Ageable)) {
            return;
        }

        Player player = (Player) ent;
        Ageable target = (Ageable) entTarget;
        PlayerInventory playerInv = player.getInventory();

        if (playerInv.getItemInMainHand().getType() != Material.MILK_BUCKET) {
            return;
        }

        if (!plugin.getConfig().getBoolean("works-on-hostile-mobs")) {
            if (!(entTarget instanceof Animals || entTarget instanceof Villager)) {
                return;

            }
        }

        if (!plugin.getConfig().getBoolean("works-on-villagers")) {
            if (entTarget instanceof Villager) {
                return;
            }
        }

        event.setCancelled(true);
        if (target.isAdult()) {
            target.setBaby();
            if (player.getGameMode() != GameMode.CREATIVE) {
                playerInv.setItemInMainHand(new ItemStack(Material.BUCKET));
            }
        }

    }

}
