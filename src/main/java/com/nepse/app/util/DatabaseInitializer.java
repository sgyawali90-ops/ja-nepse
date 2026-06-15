package com.nepse.app.util;

import com.nepse.app.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void init() {
        try (Connection conn = DatabaseConfig.connect();
             Statement stmt = conn.createStatement()) {

            String sql = """
                CREATE TABLE IF NOT EXISTS trades (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    symbol TEXT,
                    buyer INTEGER,
                    seller INTEGER,
                    quantity INTEGER,
                    rate REAL
                );
            """;

            stmt.execute(sql);
            System.out.println("Database ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}