package com.unfamoussoul.limboQ.config;

import dev.dejvokep.boostedyaml.YamlDocument;
import dev.dejvokep.boostedyaml.block.implementation.Section;
import org.jetbrains.annotations.NotNull;

public class Config {

    public static final String PRFX = "{PRFX}";
    public static final String LIMBO_Q = "LimboQ";

    public String prefix;

    public String mainServer = "survival";
    public Boolean mainQueueOnLogin = true;
    public Boolean mainEnableKickMessage = false;
    public String mainKickMessage = "The server is full";
    public Integer mainCheckInterval = 2;

    public String worldName = LIMBO_Q;
    public Double worldX = 0.5;
    public Double worldY = 0.0;
    public Double worldZ = 0.5;
    public Float worldYaw = 90.0F;
    public Float worldPitch = 0.0F;
    public String worldDimension = "THE_END";
    public Integer worldTime = 18000;
    public String worldGamemode = "SURVIVAL";
    public Integer worldViewDistance = 2;
    public Integer worldSimulationDistance = 2;

    public String localeQueueMessage = "{PRFX} Your position in queue: {0}";
    public String localeConnectingMessage = "{PRFX} <green>Connecting to the server!";
    public String localeServerOffline = "{PRFX} <red>Server is offline!";
    public String localeReload = "<green>reloaded!";
    public String localeReloadFailed = "<red>Reload failed!";

    public Config(@NotNull YamlDocument yaml) {
        prefix = yaml.getString("prefix", LIMBO_Q);

        loadMain(yaml.getSection("main"));
        loadWorld(yaml.getSection("world"));
        loadLocale(yaml.getSection("locale"));
    }
    
    private void loadMain(Section section) {
        if (section == null) return;

        mainServer = section.getString("server", "survival");
        mainQueueOnLogin = section.getBoolean("queue-on-login", true);
        mainEnableKickMessage = section.getBoolean("enable-kick-message", false);
        mainKickMessage = section.getString("kick-message", "The server is full");
        mainCheckInterval = section.getInt("check-interval", 2000);
    }
    
    private void loadWorld(Section section) {
        if (section == null) return;

        worldName = section.getString("name", LIMBO_Q);
        worldX = section.getDouble("x", 0.5);
        worldY = section.getDouble("y", 1.0);
        worldZ = section.getDouble("z", 0.5);
        worldYaw = section.getFloat("yaw", 90.0F);
        worldPitch = section.getFloat("pitch", 0.0F);
        worldDimension = section.getString("dimension", "THE_END");
        worldTime = section.getInt("time", 18000);
        worldGamemode = section.getString("gamemode", "SURVIVAL");
        worldViewDistance = section.getInt("view-distance", 2);
        worldSimulationDistance = section.getInt("simulation-distance", 2);
    }
    
    private void loadLocale(Section section) {
        if (section == null) return;
        
        localeQueueMessage = section.getString("queue-message", "{PRFX} Your position in queue: {0}").replace(PRFX, prefix);
        localeConnectingMessage = section.getString("connecting-message", "{PRFX} <green>Connecting to the server!").replace(PRFX, prefix);
        localeServerOffline = section.getString("server-offline", "{PRFX} <red>Server is offline!").replace(PRFX, prefix);
        localeReload = section.getString("reload", "<green>reloaded!").replace(PRFX, prefix);
        localeReloadFailed = section.getString("reload-failed", "<red>Reload failed!").replace(PRFX, prefix);
    }
}
