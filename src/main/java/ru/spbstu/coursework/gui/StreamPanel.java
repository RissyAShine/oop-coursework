
package ru.spbstu.coursework.gui;

import ru.spbstu.lab4.StreamOperations;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class StreamPanel extends JPanel {

    private final StreamOperations operations = new StreamOperations();

    private final JComboBox<String> operationBox =
            new JComboBox<>(new String[]{
                    "Среднее значение",
                    "Преобразование строк",
                    "Квадраты уникальных элементов",
                    "Последний элемент коллекции",
                    "Сумма чётных чисел",
                    "Преобразование строк в Map"
            });

    private final JTextArea input = new JTextArea("1, 2, 2, 3, 4, 4, 5");
    private final JTextArea output = new JTextArea();

    public StreamPanel() {
        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Обработка коллекций — Stream API");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        JPanel controls = new JPanel(new BorderLayout(0, 10));
        controls.add(title, BorderLayout.NORTH);
        controls.add(operationBox, BorderLayout.CENTER);
        controls.add(new JLabel("Введите элементы коллекции через запятую:"), BorderLayout.SOUTH);

        input.setLineWrap(true);
        input.setWrapStyleWord(true);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane inputPane = new JScrollPane(input);
        inputPane.setBorder(BorderFactory.createTitledBorder("Входные данные"));
        JScrollPane outputPane = new JScrollPane(output);
        outputPane.setBorder(BorderFactory.createTitledBorder("Результат"));
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, inputPane, outputPane);splitPane.setResizeWeight(0.4);
        JButton executeButton = new JButton("Выполнить");
        executeButton.addActionListener(event -> execute());
        JButton clearButton = new JButton("Очистить результат");
        clearButton.addActionListener(event -> output.setText(""));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(executeButton);
        buttons.add(clearButton);

        operationBox.addActionListener(event -> {
            int index = operationBox.getSelectedIndex();
            if (index == 0 || index == 2 || index == 4) {
                input.setText("1, 2, 2, 3, 4, 4, 5");
            } else {
                input.setText("apple, banana, cherry");
            }

            output.setText("");
        });

        add(controls, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private List<String> readStrings() {
        String text = input.getText().strip();

        if (text.isEmpty()) {
            return List.of();
        }

        return Arrays.stream(text.split(",", -1))
                .map(String::strip)
                .toList();
    }

    private List<Integer> readNumbers() {
        return readStrings().stream()
                .map(Integer::parseInt)
                .toList();
    }

    private void execute() {
        try {
            Object result = switch (operationBox.getSelectedIndex()) {
                case 0 -> operations.average(readNumbers());
                case 1 -> operations.transformStrings(readStrings());
                case 2 -> operations.uniqueSquares(readNumbers());
                case 3 -> operations.lastElement(readStrings());
                case 4 -> operations.sumEven(
                        readNumbers().stream()
                                .mapToInt(Integer::intValue)
                                .toArray());
                case 5 -> operations.stringsToMap(readStrings());
                default -> throw new IllegalStateException(
                        "Операция не выбрана");
            };

            output.setText(String.valueOf(result));

        } catch (NumberFormatException e) {
            output.setText("Ошибка: необходимо вводить целые числа.");
        } catch (NoSuchElementException e) {
            output.setText("Ошибка: коллекция пуста.");
        } catch (IndexOutOfBoundsException e) {
            output.setText("Ошибка: обнаружена пустая строка.");
        }
    }
}