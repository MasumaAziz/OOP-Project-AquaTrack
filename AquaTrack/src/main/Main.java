

package main;

import database.DatabaseManager;
import gui.Login;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            DatabaseManager.initializeDatabase();

            new Login();

        });
    }
}
