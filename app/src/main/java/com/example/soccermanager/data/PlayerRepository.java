package com.example.soccermanager.data;

import com.example.soccermanager.model.Player;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerRepository extends Repository<Player> {
    public List<Player> filterByTeam(String team) {
        return items.stream()
                .filter(player -> player.getTeam().equalsIgnoreCase(team))
                .collect(Collectors.toList());
    }
}