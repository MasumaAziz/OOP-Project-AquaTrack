
package database;

import java.sql.*;
import java.util.*;

public class WaterIntakeDAO {

    // Add a water intake record
    public static boolean addWaterIntake(int userId, int amountMl)
            throws SQLException {

        // Validate water amount
        if (amountMl <= 0) {
            throw new IllegalArgumentException(
                    "Water amount must be greater than zero.");
        }

        String sql = "INSERT INTO WaterIntake (user_id, amount_ml) VALUES (?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, amountMl);

            return pstmt.executeUpdate() > 0;
        }
    }

    // Get today's total water consumption
    public static int getTodayTotal(int userId)
            throws SQLException {

        String sql = """
                SELECT COALESCE(SUM(amount_ml), 0)
                FROM WaterIntake
                WHERE user_id = ?
                AND date(intake_time, 'localtime') = date('now', 'localtime')
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Get user's complete water intake history
    public static List<String> getWaterIntakeHistory(int userId)
            throws SQLException {

        List<String> history = new ArrayList<>();

        String sql = """
                SELECT intake_id, amount_ml, intake_time
                FROM WaterIntake
                WHERE user_id = ?
                ORDER BY intake_time DESC
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    int intakeId = rs.getInt("intake_id");
                    int amountMl = rs.getInt("amount_ml");
                    String intakeTime = rs.getString("intake_time");

                    String record = "ID: " + intakeId
                            + " | Amount: " + amountMl + " ml"
                            + " | Time: " + intakeTime;

                    history.add(record);
                }
            }
        }

        return history;
    }

    // Delete a specific water intake record
    public static boolean deleteIntake(int intakeId, int userId)
            throws SQLException {

        String sql = "DELETE FROM WaterIntake WHERE intake_id = ? AND user_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, intakeId);
            pstmt.setInt(2, userId);

            return pstmt.executeUpdate() > 0;
        }
    }
}
