package com.mmcoe.assignment5;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {

    private DBUtil() {

    }

    public static Connection getConnection() throws SQLException {

        Properties prop = new Properties();

        try(FileReader reader = new FileReader("src/db.info")) {
            prop.load(reader);
        }
        catch(IOException e) {
            throw new SQLException("Unable to read db.info file", e);
        }

        String url = prop.getProperty("url");
        String user = prop.getProperty("user");
        String password = prop.getProperty("password");

        return DriverManager.getConnection(url, user, password);
    }
}