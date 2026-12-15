package ru.spbstu.coursework.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        super("ООП - Курсовая работа");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
        String[] labs = {
                "1. Паттерн Strategy",
                "2. Reflection API",
                "3. Переводчик",
                "4. Stream API"
        };

        JList<String> labList = new JList<>(labs);
        labList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        labList.setFixedCellHeight(42);
        CardLayout cardLayout = new CardLayout();
        JPanel content = new JPanel(cardLayout);

        content.add(new StrategyPanel(), "0");
        content.add(new ReflectionPanel(), "1");
        content.add(new TranslatorPanel(), "2");
        content.add(new StreamPanel(), "3");

        labList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                cardLayout.show(content, String.valueOf(labList.getSelectedIndex()));
            }
        });

        JPanel sidebar = new JPanel(new BorderLayout(0, 15));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        sidebar.setPreferredSize(new Dimension(250, 0));

        JLabel title = new JLabel("Практические работы");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        JLabel author = new JLabel("<html>Масёнис А.А.<br>СПбПУ · 40322/1</html>");

        sidebar.add(title, BorderLayout.NORTH);
        sidebar.add(new JScrollPane(labList), BorderLayout.CENTER);
        sidebar.add(author, BorderLayout.SOUTH);
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        labList.setSelectedIndex(0);
    }
}