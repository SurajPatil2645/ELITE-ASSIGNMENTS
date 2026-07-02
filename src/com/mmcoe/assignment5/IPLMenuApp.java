package com.mmcoe.assignment5;

import java.sql.SQLException;
import java.util.Scanner;

public class IPLMenuApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IPLRepository repo = new IPLRepository();

        int choice;

        do {

            System.out.println("\n===== IPL MENU =====");
            System.out.println("1. Add Player");
            System.out.println("2. View Team Players");
            System.out.println("3. Update Player Amount");
            System.out.println("4. Delete Player");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch(choice) {

                    case 1:

                        System.out.print("Enter Team Name: ");
                        String team = sc.nextLine();

                        System.out.print("Enter Player Name: ");
                        String player = sc.nextLine();

                        System.out.print("Enter Jersey Number: ");
                        int jersey = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Role: ");
                        String role = sc.nextLine();

                        System.out.print("Enter Nationality: ");
                        String nationality = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        repo.addPlayer(
                                team,
                                player,
                                jersey,
                                role,
                                nationality,
                                amount);

                        break;

                    case 2:

                        System.out.print("Enter Team Name: ");
                        String teamName = sc.nextLine();

                        repo.displayPlayers(teamName);

                        break;

                    case 3:

                        System.out.print("Enter Player Name: ");
                        String updatePlayer = sc.nextLine();

                        System.out.print("Enter New Amount: ");
                        double newAmount = sc.nextDouble();

                        repo.updateAmount(updatePlayer, newAmount);

                        break;

                    case 4:

                        System.out.print("Enter Player Name: ");
                        String deletePlayer = sc.nextLine();

                        repo.deletePlayer(deletePlayer);

                        break;

                    case 5:

                        System.out.println("Thank You!");
                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } while(choice != 5);

        sc.close();
    }
}