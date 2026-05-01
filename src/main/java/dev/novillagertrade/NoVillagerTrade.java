package dev.novillagertrade;
import org.bukkit.plugin.java.JavaPlugin;
public class NoVillagerTrade extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("NoVillagerTrade enabled!");
        getServer().getPluginManager().registerEvents(new TradeListener(this), this);
        saveDefaultConfig();
    }
    @Override
    public void onDisable() {
        getLogger().info("NoVillagerTrade disabled.");
    }
}
