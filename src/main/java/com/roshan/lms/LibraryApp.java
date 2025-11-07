package com.roshan.lms;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class LibraryApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new LibraryUI().setVisible(true));
    }
}
