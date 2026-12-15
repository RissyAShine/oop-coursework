package ru.spbstu.coursework.gui;

import ru.spbstu.lab1.*;
import javax.swing.*;
import java.awt.*;

public class StrategyPanel extends JPanel {

    private final Hero hero = new Hero(new WalkingStrategy());
    private final JTextField fromField = new JTextField("Castle");
    private final JTextField toField = new JTextField("Forest");
    private final JComboBox<String> strategyBox = new JComboBox<>(new String[]{"Пешком", "На лошади", "Полёт"});
    private final JTextArea output = new JTextArea();

    public StrategyPanel() {
        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel title = new JLabel("Перемещение героя");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));

        form.add(new JLabel("Начальная точка:"));
        form.add(fromField);
        form.add(new JLabel("Конечная точка:"));
        form.add(toField);
        form.add(new JLabel("Способ перемещения:"));
        form.add(strategyBox);

        JButton executeButton = new JButton("Выполнить");
        executeButton.addActionListener(event -> moveHero());
        JButton clearButton = new JButton("Очистить результат");
        clearButton.addActionListener(event -> output.setText(""));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(executeButton);
        buttons.add(clearButton);

        JPanel controls = new JPanel(new BorderLayout(0, 15));
        controls.add(title, BorderLayout.NORTH);
        controls.add(form, BorderLayout.CENTER);
        controls.add(buttons, BorderLayout.SOUTH);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Результат выполнения"));

        add(controls, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void moveHero() {
        String from = fromField.getText().strip();
        String to = toField.getText().strip();

        if (from.isEmpty() || to.isEmpty()) {
            output.append("Точки не должны быть пустыми.\n");
            return;
        }

        switch (strategyBox.getSelectedIndex()) {
            case 0 -> hero.setStrategy(new WalkingStrategy());
            case 1 -> hero.setStrategy(new HorseStrategy());
            case 2 -> hero.setStrategy(new FlyingStrategy());
        }

        output.append(hero.move(from, to) + "\n");
    }
}