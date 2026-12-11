
package database;
import java.sql.*;

public class DatabaseManager {

    
    private static final String URL = "jdbc:sqlite:aquatrack.db";

    public static Connection getConnection() throws SQLException {

        Connection connection = DriverManager.getConnection(URL);

        try (Statement stmt = connection.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    public static void initializeDatabase() {

        String createUsersTable = """ 
                CREATE TABLE IF NOT EXISTS Users (
                    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password_hash TEXT NOT NULL,
                    weight REAL NOT NULL CHECK(weight > 0),
                    created_at TEXT DEFAULT CURRENT_TIMESTAMP
                )
                """;

        String createWaterIntakeTable = """
                CREATE TABLE IF NOT EXISTS WaterIntake (
                    intake_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER NOT NULL,
                    amount_ml INTEGER NOT NULL CHECK(amount_ml > 0),
                    intake_time TEXT DEFAULT CURRENT_TIMESTAMP,

                    FOREIGN KEY (user_id)
                    REFERENCES Users(user_id)
                    ON DELETE CASCADE
                )
                """;

        try (Connection connection = getConnection();
             Statement stmt = connection.createStatement()) {

            stmt.execute(createUsersTable);
            stmt.execute(createWaterIntakeTable);

            System.out.println("Database and tables created successfully!");

        } catch (SQLException e) {
            System.out.println("Database initialization failed!");
            e.printStackTrace();
        }
    }
    
}
