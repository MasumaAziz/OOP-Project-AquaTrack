package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

import database.UserDAO;

public class Settings extends JFrame {

    private final int userId;

    private JTextField weightField;
    private JTextField goalField;
    private JCheckBox reminderCheck;
    private JComboBox<String> intervalBox;

    public Settings(int userId) {

        this.userId = userId;

        setTitle("AquaTrack - Settings");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(220, 25, 200, 40);
        title.setForeground(new Color(0, 102, 153));
        mainPanel.add(title);

        JLabel weightLabel = new JLabel("Body Weight (kg)");
        weightLabel.setBounds(80, 100, 150, 30);
        mainPanel.add(weightLabel);

        weightField = new JTextField();
        weightField.setBounds(250, 100, 200, 30);
        mainPanel.add(weightField);

        JLabel goalLabel = new JLabel("Daily Water Goal (ml)");
        goalLabel.setBounds(80, 160, 160, 30);
        mainPanel.add(goalLabel);

        goalField = new JTextField();
        goalField.setBounds(250, 160, 200, 30);
        goalField.setEditable(false);
        mainPanel.add(goalField);

        reminderCheck = new JCheckBox("Enable Water Reminders");
        reminderCheck.setBounds(80, 220, 300, 30);
        reminderCheck.setBackground(new Color(240, 248, 255));
        mainPanel.add(reminderCheck);

        JLabel intervalLabel = new JLabel("Reminder Interval");
        intervalLabel.setBounds(80, 270, 150, 30);
        mainPanel.add(intervalLabel);

        String[] intervals = {
                "30 Minutes",
                "1 Hour",
                "2 Hours"
        };

        intervalBox = new JComboBox<>(intervals);
        intervalBox.setBounds(250, 270, 200, 30);
        mainPanel.add(intervalBox);

        JButton updateButton = new JButton("Update Goal");
        updateButton.setBounds(80, 340, 140, 40);
        updateButton.setBackground(new Color(0, 153, 204));
        updateButton.setForeground(Color.WHITE);
        mainPanel.add(updateButton);

        JButton saveButton = new JButton("Save Settings");
        saveButton.setBounds(240, 340, 140, 40);
        saveButton.setBackground(new Color(0, 102, 153));
        saveButton.setForeground(Color.WHITE);
        mainPanel.add(saveButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(400, 340, 100, 40);
        backButton.setBackground(new Color(0, 102, 153));
        backButton.setForeground(Color.WHITE);
        mainPanel.add(backButton);

        // Load current weight from database
        loadSettings();

        // Calculate goal
        updateButton.addActionListener(e -> calculateGoal());

        // Save updated weight
        saveButton.addActionListener(e -> saveSettings());

        // Return to Dashboard
        backButton.addActionListener(e -> {
            new Dashboard(userId);
            dispose();
        });

        add(mainPanel);
        setVisible(true);
    }

    private void loadSettings() {

        try {

            double weight = UserDAO.getWeightByUserId(userId);

            weightField.setText(String.valueOf(weight));

            int goal = (int) Math.round(weight * 32.5);

            goalField.setText(String.valueOf(goal));

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Could not load settings from database.");

            e.printStackTrace();
        }
    }

    private void calculateGoal() {

        try {

            double weight = Double.parseDouble(weightField.getText());

            if (weight < 20 || weight > 300) {

                JOptionPane.showMessageDialog(this,
                        "Weight must be between 20 and 300 kg.");

                return;
            }

            int goal = (int) Math.round(weight * 32.5);

            goalField.setText(String.valueOf(goal));

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid weight.");
        }
    }

    private void saveSettings() {

        try {

            double weight = Double.parseDouble(weightField.getText());

            if (weight < 20 || weight > 300) {

                JOptionPane.showMessageDialog(this,
                        "Weight must be between 20 and 300 kg.");

                return;
            }

            // Save weight in SQLite
            UserDAO.updateWeight(userId, weight);

            int goal = (int) Math.round(weight * 32.5);

            goalField.setText(String.valueOf(goal));

            JOptionPane.showMessageDialog(this,
                    "Settings Saved Successfully!\n\n"
                    + "Weight: " + weight + " kg\n"
                    + "Daily Goal: " + goal + " ml\n"
                    + "Reminders: " + reminderCheck.isSelected()
                    + "\nInterval: "
                    + intervalBox.getSelectedItem());

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid weight.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Could not save settings to database.");

            e.printStackTrace();
        }
    }
}
