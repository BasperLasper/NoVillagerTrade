package dev.novillagertrade;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.entity.Villager;
import org.bukkit.entity.WanderingTrader;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
public class TradeListener implements Listener {
    private final NoVillagerTrade plugin;
    public TradeListener(NoVillagerTrade plugin) { this.plugin = plugin; }
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (event.getRightClicked() instanceof Villager || event.getRightClicked() instanceof WanderingTrader) {
            Player player = event.getPlayer();
            if (player.hasPermission("novillagertrade.bypass")) return;
            event.setCancelled(true);
            player.sendMessage(Component.text(plugin.getConfig().getString("blocked-message", "You cannot trade with villagers!"), NamedTextColor.RED));
        }
    }
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onInventoryClick(InventoryClickEvent event) {
        if (event.getInventory().getHolder() instanceof Villager || event.getInventory().getHolder() instanceof WanderingTrader) {
            if (event.getWhoClicked() instanceof Player player) {
                if (player.hasPermission("novillagertrade.bypass")) return;
                event.setCancelled(true);
            }
        }
    }
}
