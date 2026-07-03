package com.hask.flatbedrock;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.ChunkPopulateEvent;

import java.util.HashSet;
import java.util.Set;

public class FlatBedrockListener implements Listener {

    private final Set<String> worlds = new HashSet<>();

    public void addWorld(String worldName) {
        worlds.add(worldName.toLowerCase());
    }

    public boolean hasWorld(String worldName) {
        return worlds.contains(worldName.toLowerCase());
    }

    @EventHandler
    public void onChunkPopulate(ChunkPopulateEvent e) {
        if (!worlds.contains(e.getWorld().getName().toLowerCase())) return;

        Chunk chunk = e.getChunk();
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                // false = sem física, evita recursão infinita por carregamento de chunks adjacentes
                chunk.getBlock(x, 0, z).setTypeIdAndData(Material.BEDROCK.getId(), (byte) 0, false);
                for (int y = 1; y <= 4; y++) {
                    if (chunk.getBlock(x, y, z).getType() == Material.BEDROCK) {
                        chunk.getBlock(x, y, z).setTypeIdAndData(Material.STONE.getId(), (byte) 0, false);
                    }
                }
            }
        }
    }
}
