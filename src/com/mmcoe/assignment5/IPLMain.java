package com.mmcoe.assignment5;

import java.util.Scanner;

public class IPLMain {

    public static void main(String[] args) {

        IPLService service = new IPLService();

        IPLDataProvider.loadTeams(service);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter IPL Team Name : ");
        String teamName = scanner.nextLine().trim();

        try {
            Team team = service.searchTeam(teamName);
            service.showTeamDetails(team);
        }
        catch (TeamNotFoundException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}