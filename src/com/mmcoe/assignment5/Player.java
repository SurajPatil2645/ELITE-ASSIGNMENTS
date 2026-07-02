package com.mmcoe.assignment5;

public class Player {

    private String playerName;
    private int jerseyNo;
    private String role;
    private String nationality;
    private double auctionPrice;

    public Player(String playerName,
                  int jerseyNo,
                  String role,
                  String nationality,
                  double auctionPrice) {

        this.playerName = playerName;
        this.jerseyNo = jerseyNo;
        this.role = role;
        this.nationality = nationality;
        this.auctionPrice = auctionPrice;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getJerseyNo() {
        return jerseyNo;
    }

    public String getRole() {
        return role;
    }

    public String getNationality() {
        return nationality;
    }

    public double getAuctionPrice() {
        return auctionPrice;
    }

    @Override
    public String toString() {
        return playerName
                + " | Jersey No: " + jerseyNo
                + " | " + role
                + " | " + nationality
                + " | ₹" + auctionPrice + " Cr";
    }
}