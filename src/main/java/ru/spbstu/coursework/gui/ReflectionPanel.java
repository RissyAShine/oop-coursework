package ru.spbstu.coursework.gui;

import ru.spbstu.lab2.ExampleMethods;
import ru.spbstu.lab2.MethodInvoker;
import javax.swing.*;
import java.awt.*;

public class ReflectionPanel extends JPanel {

    private final MethodInvoker invoker = new MethodInvoker();
    private final JTextArea output = new JTextArea();

    public ReflectionPanel() {
        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel title = new JLabel("Аннотации и Reflection API");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        JLabel description = new JLabel(
                "<html>Вызов аннотированных защищённых и приватных "
                        + "методов.<br>Аргументы определяются автоматически "
                        + "с помощью Reflection API.</html>");

        JButton executeButton = new JButton("Вызвать методы");
        executeButton.addActionListener(event -> invokeMethods());
        JButton clearButton = new JButton("Очистить результат");
        clearButton.addActionListener(event -> output.setText(""));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(executeButton);
        buttons.add(clearButton);
        JPanel controls = new JPanel(new BorderLayout(0, 15));
        controls.add(title, BorderLayout.NORTH);
        controls.add(description, BorderLayout.CENTER);
        controls.add(buttons, BorderLayout.SOUTH);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(output);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Результат выполнения"));

        add(controls, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void invokeMethods() {
        try {
            var results = invoker.invokeAnnotatedMethods(new ExampleMethods());
            output.setText(String.join("\n", results));
            output.append("\n\nКоличество вызовов: " + results.size());
        } catch (ReflectiveOperationException e) {
            output.setText("Ошибка вызова методов: " + e.getMessage());
        }
    }
}