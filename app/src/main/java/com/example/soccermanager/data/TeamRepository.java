package com.example.soccermanager.data;

import com.example.soccermanager.model.Team;

import java.util.List;
import java.util.stream.Collectors;

public class TeamRepository extends Repository<Team> {
    public List<Team> filterByLeague(String league) {
        return items.stream()
                .filter(team -> team.getLeague().equalsIgnoreCase(league))
                .collect(Collectors.toList());
    }
}