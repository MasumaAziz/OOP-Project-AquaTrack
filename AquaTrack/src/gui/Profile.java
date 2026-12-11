
package gui;

import database.UserDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class Profile extends JFrame {

    private final int userId;
    private JLabel weightLabel;
    private JTextField weightField;

    public Profile(int userId) {
        this.userId = userId;

        setTitle("AquaTrack - Profile");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        panel.setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("My Profile", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        weightLabel = new JLabel("Current Weight: Loading...");
        weightLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        weightField = new JTextField();
        weightField.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton updateButton = new JButton("Update Weight");
        JButton backButton = new JButton("Back");

updateButton.addActionListener(e -> updateWeight());

backButton.addActionListener(e -> {
    new Dashboard(userId);
    dispose();
});
        panel.add(title);
        panel.add(weightLabel);
        panel.add(weightField);
        panel.add(updateButton);
        panel.add(backButton);

        add(panel);

        loadProfile();
        setVisible(true);
    }

    private void loadProfile() {
        try {
            double weight = UserDAO.getWeightByUserId(userId);

            if (weight > 0) {
                weightLabel.setText("Current Weight: " + weight + " kg");
                weightField.setText(String.valueOf(weight));
            } else {
                weightLabel.setText("Weight information not found.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load profile.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }

    private void updateWeight() {
        try {
            double newWeight = Double.parseDouble(weightField.getText());

            if (newWeight < 20 || newWeight > 300) {
                JOptionPane.showMessageDialog(
                        this,
                        "Weight must be between 20 and 300 kg."
                );
                return;
            }

            UserDAO.updateWeight(userId, newWeight);

            JOptionPane.showMessageDialog(
                    this,
                    "Weight updated successfully!"
            );

            loadProfile();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid weight."
            );

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not update weight.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
            e.printStackTrace();
        }
    }
}
