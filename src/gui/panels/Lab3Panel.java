package gui.panels;

import Lab3.Exceptions.FileReadException;
import Lab3.Exceptions.InvalidFileFormatException;
import Lab3.Translator.Translator;
import gui.components.TextOutputArea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Lab3Panel extends JPanel {
    private TextOutputArea outputArea;
    private JTextArea inputTextArea;
    private JTextField dictionaryPathField;
    private JTextField textFilePathField;
    private Translator translator;
    private JFileChooser fileChooser;

    public Lab3Panel() {
        translator = new Translator();
        fileChooser = new JFileChooser();
        initializeGUI();
        loadDictionaryAutomatically();
    }

    private void initializeGUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = createControlPanel();
        JPanel ioPanel = createIOPanel();

        add(controlPanel, BorderLayout.NORTH);
        add(ioPanel, BorderLayout.CENTER);
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Управление переводчиком"));

        JPanel dictionaryPanel = new JPanel(new BorderLayout(5, 5));
        JLabel dictLabel = new JLabel("Файл словаря:");
        dictionaryPathField = new JTextField("src/Lab3/input/dictionary.txt");

        dictionaryPathField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                loadDictionaryAutomatically();
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                loadDictionaryAutomatically();
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                loadDictionaryAutomatically();
            }
        });

        JButton browseDictButton = new JButton("Обзор...");
        browseDictButton.addActionListener(e -> browseFile(dictionaryPathField));

        dictionaryPanel.add(dictLabel, BorderLayout.WEST);
        dictionaryPanel.add(dictionaryPathField, BorderLayout.CENTER);
        dictionaryPanel.add(browseDictButton, BorderLayout.EAST);

        JPanel textFilePanel = new JPanel(new BorderLayout(5, 5));
        JLabel textFileLabel = new JLabel("Файл с текстом:");
        textFilePathField = new JTextField("src/Lab3/input/text.txt");

        textFilePathField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadTextFileAutomatically(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadTextFileAutomatically(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadTextFileAutomatically(); }
        });

        JButton browseTextFileButton = new JButton("Обзор...");
        browseTextFileButton.addActionListener(e -> browseFile(textFilePathField));

        textFilePanel.add(textFileLabel, BorderLayout.WEST);
        textFilePanel.add(textFilePathField, BorderLayout.CENTER);
        textFilePanel.add(browseTextFileButton, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        JButton translateButton = new JButton("Перевести");
        translateButton.addActionListener(new TranslateListener());

        JButton saveUnknownButton = new JButton("Сохранить неизвестные слова");
        saveUnknownButton.addActionListener(new SaveUnknownListener());

        JButton clearButton = new JButton("Очистить");
        clearButton.addActionListener(e -> {
            inputTextArea.setText("");
            outputArea.clear();
        });

        buttonPanel.add(translateButton);
        buttonPanel.add(saveUnknownButton);
        buttonPanel.add(clearButton);

        panel.add(dictionaryPanel);
        panel.add(textFilePanel);
        panel.add(buttonPanel);

        return panel;
    }

    private JPanel createIOPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Ввод текста"));

        inputTextArea = new JTextArea();
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane inputScroll = new JScrollPane(inputTextArea);
        inputScroll.setPreferredSize(new Dimension(300, 200));

        inputPanel.add(inputScroll, BorderLayout.CENTER);

        outputArea = new TextOutputArea();

        panel.add(inputPanel);
        panel.add(outputArea);

        return panel;
    }

    private void browseFile(JTextField textField) {
        int returnValue = fileChooser.showOpenDialog(Lab3Panel.this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            textField.setText(selectedFile.getAbsolutePath());
        }
    }

    private void loadDictionaryAutomatically() {
        String dictPath = dictionaryPathField.getText().trim();

        if (dictPath.isEmpty()) {
            translator = new Translator();
            outputArea.appendText("Словарь очищен (путь не указан)\n");
            return;
        }

        try {
            translator = new Translator();
            translator.loadDictionaryFromFile(dictPath);
            outputArea.appendText("Словарь загружен: " + dictPath + "\n");
        } catch (InvalidFileFormatException | FileReadException ex) {
            outputArea.appendText("Ошибка загрузки словаря: " + ex.getMessage() + "\n");
            translator = new Translator();
        }
    }

    private void loadTextFileAutomatically() {
        String textFilePath = textFilePathField.getText().trim();
        if (textFilePath.isEmpty()) {
            return;
        }

        try {
            String fileContent = Files.readString(java.nio.file.Paths.get(textFilePath));
            inputTextArea.setText(fileContent);
            outputArea.appendText("Текст загружен из файла\n");
        } catch (IOException ex) {
            outputArea.appendText("Ошибка загрузки текста: " + ex.getMessage() + "\n");
        }
    }

    private class TranslateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String inputText = inputTextArea.getText().trim();
            if (inputText.isEmpty()) {
                outputArea.appendText("Ошибка: Введите текст для перевода\n");
                return;
            }

            try {
                outputArea.clear();

                String translation = translator.translate(inputText);
                outputArea.appendText(translation + "\n");

            } catch (Exception ex) {
                outputArea.appendText("Ошибка перевода: " + ex.getMessage() + "\n");
            }
        }
    }

    private class SaveUnknownListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String currentDir = System.getProperty("user.dir");
                outputArea.appendText("Текущая директория: " + currentDir + "\n");

                String result = translator.saveUnknownWords();
                outputArea.appendText("\n" + result + "\n");

            } catch (Exception ex) {
                outputArea.appendText("Ошибка сохранения неизвестных слов: " + ex.getMessage() + "\n");
            }
        }
    }
}