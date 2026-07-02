package com.mmcoe.assignment5;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseFactory {

    private DatabaseFactory() {

    }

    public static Connection createConnection()
            throws SQLException {

        Properties properties = new Properties();

        try(FileReader file =
                    new FileReader("src/db.info")) {

            properties.load(file);
        }
        catch(IOException e) {

            throw new SQLException(
                    "Unable to read database configuration file.",
                    e
            );
        }

        String url =
                properties.getProperty("url");

        String username =
                properties.getProperty("username");

        String password =
                properties.getProperty("password");

        return DriverManager.getConnection(
                url,
                username,
                password
        );
    }
}