package com.example.soccermanager.data;

import com.example.soccermanager.model.Match;

import java.util.List;
import java.util.stream.Collectors;

public class MatchRepository extends Repository<Match> {
    public List<Match> filterByTeam(String team) {
        return items.stream()
                .filter(match -> match.getHomeTeam().equalsIgnoreCase(team)
                        || match.getAwayTeam().equalsIgnoreCase(team))
                .collect(Collectors.toList());
    }
}