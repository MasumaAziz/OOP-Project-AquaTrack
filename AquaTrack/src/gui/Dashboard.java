package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

import database.UserDAO;
import database.WaterIntakeDAO;

public class Dashboard extends JFrame {

    private final int userId;

    private int dailyGoal;
    private int totalWater;

    private JLabel goalValue;
    private JLabel totalValue;
    private JLabel remainingValue;
    private JLabel progressText;
    private JProgressBar progressBar;

    public Dashboard(int userId) {

        this.userId = userId;

        setTitle("AquaTrack - Dashboard");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(230, 245, 255));

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(7, 1, 5, 10));
        sidebar.setBackground(new Color(0, 100, 150));
        sidebar.setPreferredSize(new Dimension(180, 0));

        JLabel logo = new JLabel("AquaTrack", JLabel.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        sidebar.add(logo);

        JButton dashboardButton = createButton("Dashboard");
        JButton profileButton = createButton("Profile");
        JButton historyButton = createButton("History");
        JButton settingsButton = createButton("Settings");
        JButton logoutButton = createButton("Logout");

        sidebar.add(dashboardButton);
        sidebar.add(profileButton);
        sidebar.add(historyButton);
        sidebar.add(settingsButton);
        sidebar.add(new JLabel(""));
        sidebar.add(logoutButton);

        // DASHBOARD CONTENT
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 245, 255));

        JLabel title = new JLabel("Welcome to AquaTrack!");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(0, 100, 150));
        title.setBounds(40, 30, 450, 40);
        panel.add(title);

        JLabel subtitle = new JLabel("Small sips, healthier habits.");
        subtitle.setFont(new Font("Arial", Font.ITALIC, 14));
        subtitle.setBounds(40, 75, 400, 25);
        panel.add(subtitle);

        JLabel heading1 = new JLabel("Your Personalized Daily Goal");
        heading1.setFont(new Font("Arial", Font.BOLD, 18));
        heading1.setBounds(40, 130, 400, 30);
        panel.add(heading1);

        goalValue = new JLabel("Daily Goal: Loading...");
        goalValue.setFont(new Font("Arial", Font.BOLD, 16));
        goalValue.setBounds(60, 170, 400, 25);
        panel.add(goalValue);

        JLabel heading2 = new JLabel("Add Your Water");
        heading2.setFont(new Font("Arial", Font.BOLD, 18));
        heading2.setBounds(40, 220, 350, 30);
        panel.add(heading2);

        totalValue = new JLabel("Total water: Loading...");
        totalValue.setFont(new Font("Arial", Font.BOLD, 16));
        totalValue.setBounds(60, 260, 400, 25);
        panel.add(totalValue);

        JButton add100 = createButton("+100 ml");
        add100.setBounds(60, 300, 100, 35);
        add100.addActionListener(e -> addWater(100));
        panel.add(add100);

        JButton add250 = createButton("+250 ml");
        add250.setBounds(180, 300, 100, 35);
        add250.addActionListener(e -> addWater(250));
        panel.add(add250);

        JButton add500 = createButton("+500 ml");
        add500.setBounds(300, 300, 100, 35);
        add500.addActionListener(e -> addWater(500));
        panel.add(add500);

        JLabel heading3 = new JLabel("Your Progress");
        heading3.setFont(new Font("Arial", Font.BOLD, 18));
        heading3.setBounds(40, 370, 350, 30);
        panel.add(heading3);

        …
