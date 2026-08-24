package nl.minecraftlink;

import org.bukkit.plugin.java.JavaPlugin;

public final class MinecraftLinkPlugin extends JavaPlugin {

    private static MinecraftLinkPlugin instance;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        getLogger().info("========================================");
        getLogger().info(" MinecraftLink");
        getLogger().info(" Version: " + getDescription().getVersion());
        getLogger().info(" Minecraft: 1.12.2");
        getLogger().info(" Java: " + System.getProperty("java.version"));
        getLogger().info("========================================");

        /*
         * Volgende stap:
         *
         * 1. ConfigManager
         * 2. DatabaseManager
         * 3. DiscordManager
         * 4. LinkManager
         * 5. Commands
         * 6. Cleanup task
         */
    }

    @Override
    public void onDisable() {
        getLogger().info("MinecraftLink disabled.");

        instance = null;
    }

    public static MinecraftLinkPlugin getInstance() {
        if (instance == null) {
            throw new IllegalStateException(
                    "MinecraftLink has not been initialized."
            );
        }

        return instance;
    }
}