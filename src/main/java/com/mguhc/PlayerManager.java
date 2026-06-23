package com.mguhc;

import org.bukkit.entity.Player;

import java.util.*;

public class PlayerManager {
    private static PlayerManager instance;

    public PlayerManager() {
        instance = this;
    }
    private final List<Player> players = new ArrayList<>();
    private final Map<UUID, Integer> killMap = new HashMap<>();

    public void addPlayer(Player p) {
        players.add(p);
    }

    public void removePlayer(Player p) {
        players.remove(p);
    }

    public boolean isInPlayers(Player p) {
        return players.contains(p);
    }

    public List<Player> getPlayers() {
        return players;
    }

    public int getKills(Player player) {
        return killMap.getOrDefault(player.getUniqueId(), 0);
    }

    public void addKill(Player player) {
        killMap.put(player.getUniqueId(), killMap.getOrDefault(player.getUniqueId(), 0) + 1);
    }

    public static PlayerManager getInstance() {
        return instance;
    }
}
