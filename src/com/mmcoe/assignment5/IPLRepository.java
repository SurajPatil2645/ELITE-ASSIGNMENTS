package com.mmcoe.assignment5;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IPLRepository {

    public void addPlayer(String team,
                          String player,
                          int jersey,
                          String role,
                          String nationality,
                          double amount) throws SQLException {

        Connection conn = DBUtil.getConnection();

        String sql =
                "insert into players(team,player,jersey,role,nationality,amount) values(?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, team);
        ps.setString(2, player);
        ps.setInt(3, jersey);
        ps.setString(4, role);
        ps.setString(5, nationality);
        ps.setDouble(6, amount);

        int rows = ps.executeUpdate();

        if(rows > 0)
            System.out.println("Player inserted successfully.");

        conn.close();
    }

    public void displayPlayers(String team) throws SQLException {

        Connection conn = DBUtil.getConnection();

        String sql =
                "select * from players where team=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, team);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\nPlayers of " + team);

        while(rs.next()) {

            found = true;

            System.out.println(
                    rs.getString("player")
                    + " | #"
                    + rs.getInt("jersey")
                    + " | "
                    + rs.getString("role")
                    + " | "
                    + rs.getString("nationality")
                    + " | ₹"
                    + rs.getDouble("amount")
                    + " Cr");
        }

        if(!found)
            System.out.println("No players found.");

        conn.close();
    }

    public void updateAmount(String player,
                             double amount) throws SQLException {

        Connection conn = DBUtil.getConnection();

        String sql =
                "update players set amount=? where player=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setString(2, player);

        int rows = ps.executeUpdate();

        if(rows > 0)
            System.out.println("Player amount updated.");
        else
            System.out.println("Player not found.");

        conn.close();
    }

    public void deletePlayer(String player) throws SQLException {

        Connection conn = DBUtil.getConnection();

        String sql =
                "delete from players where player=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, player);

        int rows = ps.executeUpdate();

        if(rows > 0)
            System.out.println("Player deleted successfully.");
        else
            System.out.println("Player not found.");

        conn.close();
    }
}