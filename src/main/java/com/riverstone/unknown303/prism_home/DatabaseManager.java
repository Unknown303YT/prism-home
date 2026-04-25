package com.riverstone.unknown303.prism_home;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private File dbFile = null;
    private Connection connection;

    public void connect(File dataFolder) {
        try {
            if (!dataFolder.exists()) {
                dataFolder.mkdirs();
            }

            Class.forName("org.sqlite.JDBC");

            File file = new File(dataFolder, "database.db");
            connection = DriverManager.getConnection("jdbc:sqlite:" + file.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }
}
