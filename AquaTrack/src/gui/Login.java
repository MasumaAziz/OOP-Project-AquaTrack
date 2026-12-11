package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import database.UserDAO;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public Login() {

        setTitle("AquaTrack - Login");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("Welcome to AquaTrack");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 100, 150));
        title.setBounds(180, 40, 400, 40);
        panel.add(title);

        JLabel subtitle = new JLabel("Login to continue");
        subtitle.setFont(new Font("Arial", Font.ITALIC, 12));
        subtitle.setBounds(300, 85, 200, 25);
        panel.add(subtitle);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 18));
        userLabel.setBounds(150, 150, 350, 30);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 185, 400, 30);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passLabel.setBounds(150, 240, 350, 30);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 275, 400, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(280, 350, 120, 30);
        loginButton.setBackground(new Color(0, 120, 180));
        loginButton.setForeground(Color.WHITE);

        loginButton.addActionListener(e -> doLogin());

        panel.add(loginButton);

        JLabel note = new JLabel("Remember: Stay hydrated every day.");
        note.setFont(new Font("Arial", Font.ITALIC, 12));
        note.setBounds(230, 410, 400, 25);
        panel.add(note);

        // Register button
        JButton registerButton = new JButton("Create Account");
        registerButton.setBounds(250, 450, 180, 30);
        registerButton.setBackground(new Color(0, 120, 180));
        registerButton.setForeground(Color.WHITE);

        registerButton.addActionListener(e -> {
            new Register();
            dispose();
        });

        panel.add(registerButton);

        add(panel);

        getRootPane().setDefaultButton(loginButton);

        setVisible(true);
    }

    private void doLogin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password!");
            return;
        }

        try {

            int userId = UserDAO.login(username, password);

            if (userId != -1) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                new Dashboard(userId);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password!");
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Database error during login!");

            ex.printStackTrace();
        }
    }
}
