package com.mmcoe.assignment5;

public class PlayerRecord {

    private String team;
    private String player;
    private int jersey;
    private String role;
    private String nationality;
    private double amount;

    public PlayerRecord(String team,
                        String player,
                        int jersey,
                        String role,
                        String nationality,
                        double amount) {

        this.team = team;
        this.player = player;
        this.jersey = jersey;
        this.role = role;
        this.nationality = nationality;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return team + " | "
                + player + " | #"
                + jersey + " | "
                + role + " | "
                + nationality + " | ₹"
                + amount + " Cr";
    }
}