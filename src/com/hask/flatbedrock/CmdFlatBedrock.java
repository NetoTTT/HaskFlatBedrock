package com.hask.flatbedrock;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CmdFlatBedrock implements CommandExecutor {

    private final FlatBedrockListener listener;

    public CmdFlatBedrock(FlatBedrockListener listener) {
        this.listener = listener;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length < 2) {
            sender.sendMessage("\u00A7cUso:");
            sender.sendMessage("\u00A7c  /flatbedrock fix <mundo>  - Aplica bedrock plano e monitora novos chunks");
            sender.sendMessage("\u00A7c  /flatbedrock tp <mundo>   - Teleporta para o mundo");
            return true;
        }

        String sub = args[0].toLowerCase();

        if (sub.equals("fix")) {
            String worldName = args[1];
            World w = sender.getServer().getWorld(worldName);
            if (w == null) {
                sender.sendMessage("\u00A7cMundo " + worldName + " nao encontrado.");
                return true;
            }

            listener.addWorld(worldName);

            int total = 0;
            for (Chunk chunk : w.getLoadedChunks()) {
                for (int x = 0; x < 16; x++) {
                    for (int z = 0; z < 16; z++) {
                        chunk.getBlock(x, 0, z).setType(Material.BEDROCK);
                        for (int y = 1; y <= 4; y++) {
                            if (chunk.getBlock(x, y, z).getType() == Material.BEDROCK) {
                                chunk.getBlock(x, y, z).setType(Material.STONE);
                            }
                        }
                    }
                }
                total++;
            }

            sender.sendMessage("\u00A7aMundo " + worldName + " corrigido! (" + total + " chunks carregados)");
            sender.sendMessage("\u00A7aNovos chunks serao corrigidos automaticamente.");
            sender.sendMessage("\u00A7eChunks nao carregados serao corrigidos quando forem visitados.");
            return true;
        }

        if (sub.equals("tp")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("\u00A7cApenas jogadores podem usar este comando.");
                return true;
            }
            if (args.length < 2) {
                sender.sendMessage("\u00A7cUso: /flatbedrock tp <mundo>");
                return true;
            }
            String worldName = args[1];
            World w = sender.getServer().getWorld(worldName);
            if (w == null) {
                sender.sendMessage("\u00A7cMundo " + worldName + " nao encontrado.");
                return true;
            }
            Player p = (Player) sender;
            p.teleport(w.getSpawnLocation());
            sender.sendMessage("\u00A7aTeleportado para " + worldName + "!");
            return true;
        }

        sender.sendMessage("\u00A7cSubcomando invalido. Use fix ou tp.");
        return true;
    }
}
