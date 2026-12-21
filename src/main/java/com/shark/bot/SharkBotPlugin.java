package com.shark.bot;

import org.bukkit.plugin.java.JavaPlugin;

public class SharkBotPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Daftarin command /Bot
        if (getCommand("bot") != null) {
            getCommand("bot").setExecutor(new BotCommand());
        }
        getLogger().info("SharkBot aktif! Ketik /Bot untuk buka menu.");
    }

    @Override
    public void onDisable() {
        BotManager.removeBot();
        getLogger().info("SharkBot dimatikan.");
    }
}
