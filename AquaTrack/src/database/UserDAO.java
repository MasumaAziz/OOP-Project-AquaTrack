package database;

import java.sql.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class UserDAO {
    
    public static boolean registerUser(String username, String password, double weight)
        throws SQLException {

        String sql = "INSERT INTO Users (username, password_hash, weight) VALUES (?, ?, ?)";

        String passwordHash = hashPassword(password);

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, passwordHash);
            pstmt.setDouble(3, weight);

            pstmt.executeUpdate();

            return true;
        }
    }

    
    public static int login(String username, String password)
            throws SQLException {

        String sql = "SELECT user_id, password_hash FROM Users WHERE username = ?";

        String passwordHash = hashPassword(password);

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    String storedHash = rs.getString("password_hash");

                    if (storedHash.equals(passwordHash)) {
                        return rs.getInt("user_id");
                    }
                }
            }
        }

        return -1;
    }

    
    public static double getWeightByUserId(int userId)
            throws SQLException {

        String sql = "SELECT weight FROM Users WHERE user_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble("weight");
                }
            }
        }

        return -1;
    }

    
    public static boolean updateWeight(int userId, double weight)
            throws SQLException {

        String sql = "UPDATE Users SET weight = ? WHERE user_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, weight);
            pstmt.setInt(2, userId);

            return pstmt.executeUpdate() > 0;
        }
    }


    private static String hashPassword(String password) {

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = md.digest(
        password.getBytes(java.nio.charset.StandardCharsets.UTF_8)
    );

            StringBuilder sb = new StringBuilder();

            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}

