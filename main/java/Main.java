import ui.MainFrame;

import javax.swing.*;

/**
 * Main - Application entry point
 * 
 * This class launches the MainFrame which manages all UI pages
 * and navigation using CardLayout.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
