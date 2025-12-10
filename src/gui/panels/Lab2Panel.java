package gui.panels;

import Lab2.Processor.MethodProcessor;
import Lab2.Test.TestClass;
import gui.components.TextOutputArea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab2Panel extends JPanel {
    private TextOutputArea outputArea;

    public Lab2Panel() {
        initializeGUI();
    }

    private void initializeGUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = createControlPanel();

        outputArea = new TextOutputArea();

        add(controlPanel, BorderLayout.NORTH);
        add(outputArea, BorderLayout.CENTER);

        outputArea.appendText("Добро пожаловать в лабораторную работу 2!\n\n");
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Управление"));

        JButton executeButton = new JButton("Запустить обработку методов");
        executeButton.addActionListener(new ExecuteButtonListener());

        JButton clearButton = new JButton("Очистить вывод");
        clearButton.addActionListener(e -> outputArea.clear());

        panel.add(executeButton);
        panel.add(clearButton);

        return panel;
    }

    private class ExecuteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            outputArea.appendText("\n" + "=".repeat(60) + "\n");
            outputArea.appendText("Запуск обработки методов...\n");
            outputArea.appendText("-".repeat(40) + "\n");

            try {
                String result = MethodProcessor.processAnnotatedMethods(TestClass.class);
                outputArea.appendText(result);

            } catch (Exception ex) {
                outputArea.appendText("Ошибка: " + ex.getMessage() + "\n");
            }

            outputArea.appendText("-".repeat(40) + "\n");
            outputArea.appendText("Обработка завершена.\n");
            outputArea.appendText("=".repeat(60) + "\n\n");
        }
    }
}