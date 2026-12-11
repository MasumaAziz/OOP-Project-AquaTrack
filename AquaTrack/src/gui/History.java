package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

import database.WaterIntakeDAO;

public class History extends JFrame {

    private final int userId;
    private DefaultListModel<String> listModel;
    private JList<String> historyList;

    public History(int userId) {

        this.userId = userId;

        setTitle("AquaTrack - History");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("Water Drinking History");
        title.setBounds(150, 30, 350, 35);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(new Color(0, 100, 150));
        panel.add(title);

        listModel = new DefaultListModel<>();
        historyList = new JList<>(listModel);

        historyList.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBounds(50, 100, 480, 250);
        panel.add(scrollPane);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBounds(100, 370, 160, 35);
        deleteButton.setBackground(new Color(0, 120, 180));
        deleteButton.setForeground(Color.WHITE);

        deleteButton.addActionListener(e -> deleteSelectedRecord());

        panel.add(deleteButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(330, 370, 120, 35);
        backButton.setBackground(new Color(0, 120, 180));
        backButton.setForeground(Color.WHITE);

        backButton.addActionListener(e -> {
    new Dashboard(userId);
    dispose();
});

        panel.add(backButton);

        add(panel);

        loadHistory();

        setVisible(true);
    }

    // LOAD HISTORY FROM DATABASE
    private void loadHistory() {

        listModel.clear();

        try {

            List<String> history =
                    WaterIntakeDAO.getWaterIntakeHistory(userId);

            if (history.isEmpty()) {

                listModel.addElement(
                        "No water intake records found.");

            } else {

                for (String record : history) {
                    listModel.addElement(record);
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Could not load history.");

            e.printStackTrace();
        }
    }

    // DELETE SELECTED RECORD
    private void deleteSelectedRecord() {

        String selected = historyList.getSelectedValue();

        if (selected == null ||
                selected.equals("No water intake records found.")) {

            JOptionPane.showMessageDialog(this,
                    "Please select a record to delete.");

            return;
        }

        try {

            int intakeId = Integer.parseInt(
                    selected.split("\\|")[0]
                            .replace("ID:", "").trim()
            );

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this record?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                boolean deleted =
                        WaterIntakeDAO.deleteIntake(intakeId, userId);

                if (deleted) {

                    JOptionPane.showMessageDialog(this,
                            "Record deleted successfully!");

                    loadHistory();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Record could not be deleted.");
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Database error while deleting record.");

            e.printStackTrace();
        }
    }
}
