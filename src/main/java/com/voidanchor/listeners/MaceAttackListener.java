package com.voidanchor.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;

public class MaceAttackListener implements Listener {

    @EventHandler
    public void onMaceAttack(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();
        Entity victim = event.getEntity();

        if (attacker instanceof Player) {
            Player player = (Player) attacker;
            // Implement Density IX: Fall damage bonus
            double fallDamageBonus = player.getFallDistance() * 0.1; // Example calculation
            event.setDamage(event.getDamage() + fallDamageBonus);

            // Implement Breach IV: Ignores 60% armor
            double damageAfterArmor = event.getDamage() * 0.4; // Calculate damage after armor reduction
            event.setDamage(damageAfterArmor);

            // Implement Kinetic Battery passive: Shockwave on hit
            double shockwaveRadius = calculateShockwaveRadius(player);
            // Trigger shockwave effect logic here using shockwaveRadius
            applyShockwaveEffect(player, shockwaveRadius);
        }
    }

    private double calculateShockwaveRadius(Player player) {
        // Assume player has a method to get armor pieces count
        int armorPieces = player.getInventory().getArmorContents().length;
        return 2.0 + armorPieces * 0.5; // Example radius scaling based on armor pieces
    }

    private void applyShockwaveEffect(Player player, double radius) {
        // Logic to apply slowness V effect within the radius to nearby entities
        player.getWorld().getNearbyEntities(player.getLocation(), radius, radius, radius).forEach(entity -> {
            if (entity instanceof Player) {
                ((Player) entity).addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 100, 4)); // 100 ticks slowness V
            }
        });
    }
}