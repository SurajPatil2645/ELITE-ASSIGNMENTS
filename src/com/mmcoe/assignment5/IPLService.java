package com.mmcoe.assignment5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IPLService {

    private Map<Team, List<Player>> teamDatabase;

    public IPLService() {
        teamDatabase = new HashMap<>();
    }

    public void registerTeam(Team team, List<Player> squad) {
        teamDatabase.put(team, new ArrayList<>(squad));
    }

    public List<Player> fetchPlayers(Team team) {
        return teamDatabase.get(team);
    }

    public Team searchTeam(String teamName)
            throws TeamNotFoundException {

        for (Team t : teamDatabase.keySet()) {
            if (t.getTeamName().equalsIgnoreCase(teamName)) {
                return t;
            }
        }

        throw new TeamNotFoundException(
                "No IPL team found with name : " + teamName);
    }

    public void showTeamDetails(Team team) {

        List<Player> squad = teamDatabase.get(team);

        if (squad == null)
            return;

        System.out.println("\n========== TEAM DETAILS ==========");
        System.out.println("Team : " + team);

        int count = 1;

        for (Player p : squad) {
            System.out.println(count + ". " + p);
            count++;
        }
    }

    public Map<Team, List<Player>> getDatabase() {
        return teamDatabase;
    }
}