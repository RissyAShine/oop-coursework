package ru.spbstu.coursework;

import com.formdev.flatlaf.FlatDarkLaf;
import ru.spbstu.coursework.gui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
            FlatDarkLaf.setup();
            new MainFrame().setVisible(true);
        });
    }
}
