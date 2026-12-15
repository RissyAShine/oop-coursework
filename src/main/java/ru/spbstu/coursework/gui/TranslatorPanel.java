package ru.spbstu.coursework.gui;

import ru.spbstu.lab3.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TranslatorPanel extends JPanel {

    private final DictionaryLoader loader = new DictionaryLoader();
    private Path dictionaryPath;
    private final JTextField dictionaryField = new JTextField("Встроенный словарь");
    private final JTextArea input = new JTextArea("dog look to the window, dog look forward");
    private final JTextArea output = new JTextArea();

    public TranslatorPanel() {
        setLayout(new BorderLayout(10, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel title = new JLabel("Программа-переводчик");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));

        dictionaryField.setEditable(false);

        JButton dictionaryButton = new JButton("Выбрать словарь");
        dictionaryButton.addActionListener(event -> chooseDictionary());
        JPanel dictionaryRow = new JPanel(new BorderLayout(10, 0));
        dictionaryRow.add(dictionaryField, BorderLayout.CENTER);
        dictionaryRow.add(dictionaryButton, BorderLayout.EAST);
        JButton textButton = new JButton("Загрузить текст из файла");
        textButton.addActionListener(event -> loadText());
        JPanel controls = new JPanel(new BorderLayout(0, 10));
        controls.add(title, BorderLayout.NORTH);
        controls.add(dictionaryRow, BorderLayout.CENTER);
        controls.add(textButton, BorderLayout.SOUTH);

        input.setLineWrap(true);
        input.setWrapStyleWord(true);

        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane inputPane = new JScrollPane(input);
        inputPane.setBorder(BorderFactory.createTitledBorder("Исходный текст"));
        JScrollPane outputPane = new JScrollPane(output);
        outputPane.setBorder(BorderFactory.createTitledBorder("Перевод"));
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, inputPane, outputPane);
        splitPane.setResizeWeight(0.5);

        JButton translateButton = new JButton("Перевести");
        translateButton.addActionListener(event -> translate());

        JButton clearButton = new JButton("Очистить");
        clearButton.addActionListener(event -> {
            input.setText("");
            output.setText("");
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(translateButton);
        buttons.add(clearButton);

        add(controls, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private Path chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы", "txt"));

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath();
        }

        return null;
    }

    private void chooseDictionary() {
        Path path = chooseFile();

        if (path != null) {
            dictionaryPath = path;
            dictionaryField.setText(path.toString());
        }
    }

    private void loadText() {
        Path path = chooseFile();

        if (path != null) {
            try {
                input.setText(Files.readString(path));
                output.setText("");
            } catch (IOException | SecurityException e) {
                output.setText("Не удалось прочитать файл: " + path);
            }
        }
    }

    private void translate() {
        try {
            Translator translator = new Translator(
                    dictionaryPath == null
                            ? loader.loadDefault()
                            : loader.load(dictionaryPath)
            );
            output.setText(translator.translate(input.getText()));
        } catch (FileReadException | InvalidFileFormatException e) {
            output.setText(e.getMessage());
        }
    }
}