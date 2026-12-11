package gui;

import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.prefs.Preferences;

public class Register extends JFrame {

    private JTextField usernameField;
    private JTextField weightField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private static final Preferences prefs =
            Preferences.userNodeForPackage(Register.class);

    public Register() {

        setTitle("AquaTrack - Register");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 100, 150));
        title.setBounds(200, 25, 350, 40);
        panel.add(title);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 18));
        usernameLabel.setBounds(150, 85, 350, 30);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 117, 400, 30);
        panel.add(usernameField);

        JLabel weightLabel = new JLabel("Weight (kg)");
        weightLabel.setFont(new Font("Arial", Font.BOLD, 18));
        weightLabel.setBounds(150, 160, 350, 30);
        panel.add(weightLabel);

        weightField = new JTextField();
        weightField.setBounds(150, 192, 400, 30);
        panel.add(weightField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passwordLabel.setBounds(150, 235, 350, 30);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 267, 400, 30);
        panel.add(passwordField);

        JLabel confirmLabel = new JLabel("Confirm Password");
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 18));
        confirmLabel.setBounds(150, 310, 350, 30);
        panel.add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(150, 342, 400, 30);
        panel.add(confirmPasswordField);

        JLabel note = new JLabel(
            "Username: 3+ characters, no spaces. Password: 6+ characters."
        );
        note.setFont(new Font("Arial", Font.ITALIC, 12));
        note.setBounds(150, 385, 450, 25);
        panel.add(note);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(280, 430, 120, 30);
        registerButton.setBackground(new Color(0, 120, 180));
        registerButton.setForeground(Color.WHITE);
        registerButton.addActionListener(e -> registerUser());
        panel.add(registerButton);

        add(panel);
        setVisible(true);
    }

    private void registerUser() {

        String username = usernameField.getText().trim();
        String weight = weightField.getText().trim();

        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.length() < 3 || username.contains(" ")) {
            JOptionPane.showMessageDialog(
                    this, "Username must be at least 3 characters and contain no spaces!");
            return;
        }

        try {
            double w = Double.parseDouble(weight);

            if (w < 20 || w > 300) {
                JOptionPane.showMessageDialog(this, "Weight must be between 20 and 300 kg!");
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid weight!");
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must contain at least 6 characters!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        // Save account information
        prefs.put("username", username);
        prefs.put("passwordHash", hashPassword(password));
        prefs.put("weight", weight);
        prefs.putBoolean("registered", true);

        JOptionPane.showMessageDialog(this, "Registration Successful!");

        new Login();
        dispose();
    }

    // SAVED ACCOUNT METHODS

    public static String getSavedUsername() {
        return prefs.get("username", "User");
    }

    public static boolean isRegistered() {
        return prefs.getBoolean("registered", false);
    }

    public static boolean checkLogin(String username, String password) {

        if (!prefs.getBoolean("registered", false)) {
            return false;
        }

        String savedUser = prefs.get("username", "");
        String savedHash = prefs.get("passwordHash", "");

        return username.equals(savedUser)
                && hashPassword(password).equals(savedHash);
    }

    private static String hashPassword(String password) {

        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));

            StringBuilder result = new StringBuilder();

            for (byte b : bytes) {
                result.append(String.format("%02x", b));
            }

            return result.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            if (isRegistered()) {
                new Login();
            } else {
                new Register();
            }
        });
    }
}
