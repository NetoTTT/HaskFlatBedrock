package com.hask.flatbedrock;

import org.bukkit.plugin.java.JavaPlugin;

public class HaskFlatBedrock extends JavaPlugin {

    private static HaskFlatBedrock instance;
    private FlatBedrockListener listener;

    @Override
    public void onEnable() {
        instance = this;
        listener = new FlatBedrockListener();
        getServer().getPluginManager().registerEvents(listener, this);
        getCommand("flatbedrock").setExecutor(new CmdFlatBedrock(listener));
        getLogger().info("HaskFlatBedrock ativado.");
    }

    public static HaskFlatBedrock get() { return instance; }
}
