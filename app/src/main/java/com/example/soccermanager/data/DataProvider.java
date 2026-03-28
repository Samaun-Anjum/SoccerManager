package com.example.soccermanager.data;

import com.example.soccermanager.model.Match;
import com.example.soccermanager.model.Player;
import com.example.soccermanager.model.Team;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    public static List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("T1", "Barcelona", "Spain", "La Liga"));
        teams.add(new Team("T2", "Manchester United", "England", "Premier League"));
        teams.add(new Team("T3", "Bayern Munich", "Germany", "Bundesliga"));
        return teams;
    }

    public static List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("P1", "Lionel Messi", "Forward", "Barcelona"));
        players.add(new Player("P2", "Bruno Fernandes", "Midfielder", "Manchester United"));
        players.add(new Player("P3", "Harry Kane", "Forward", "Bayern Munich"));
        return players;
    }

    public static List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();
        matches.add(new Match("M1", "Barcelona", "Real Madrid", "2-1"));
        matches.add(new Match("M2", "Manchester United", "Liverpool", "1-0"));
        matches.add(new Match("M3", "Bayern Munich", "Dortmund", "3-2"));
        return matches;
    }
}