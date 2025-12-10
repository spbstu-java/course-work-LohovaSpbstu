package gui.panels;

import Lab4.Stream.*;
import gui.components.TextOutputArea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class Lab4Panel extends JPanel {
    private TextOutputArea outputArea;
    private JTextField averageInputField;
    private JTextField prefixInputField;
    private JTextField uniqueSquaresInputField;
    private JTextField lastElementInputField;
    private JTextField sumEvenInputField;
    private JTextField toMapInputField;

    public Lab4Panel() {
        initializeGUI();
    }

    private void initializeGUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel leftPanel = createInputPanel();

        JPanel rightPanel = createOutputPanel();

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(leftPanel),
                rightPanel
        );
        splitPane.setDividerLocation(500); // Начальная позиция разделителя
        splitPane.setResizeWeight(0.5); // Равное распределение при изменении размера

        add(splitPane, BorderLayout.CENTER);

        outputArea.appendText("Добро пожаловать в лабораторную работу 4 - Stream API\n");
        outputArea.appendText("Введите данные для каждого метода и нажмите соответствующую кнопку\n\n");
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Ввод данных для методов"));

        averageInputField = createMethodPanelWithField(panel,
                "1. Среднее значение (average):",
                "Числа через запятую (например: 1,2,3,4,5):",
                "Вычислить среднее",
                e -> executeAverage()
        );

        prefixInputField = createMethodPanelWithField(panel,
                "2. Добавление префикса (addPrefix):",
                "Слова через запятую (например: cat,dog,cow):",
                "Добавить префикс",
                e -> executeAddPrefix()
        );

        uniqueSquaresInputField = createMethodPanelWithField(panel,
                "3. Уникальные квадраты (uniqueSquares):",
                "Числа через запятую (например: 1,2,2,3,4,4,5):",
                "Найти уникальные квадраты",
                e -> executeUniqueSquares()
        );

        lastElementInputField = createMethodPanelWithField(panel,
                "4. Последний элемент (last):",
                "Элементы через запятую (например: 1,2,3,4,5):",
                "Получить последний элемент",
                e -> executeLastElement()
        );

        sumEvenInputField = createMethodPanelWithField(panel,
                "5. Сумма четных чисел (sumEven):",
                "Числа через запятую (например: 1,2,3,4,5,6):",
                "Вычислить сумму четных",
                e -> executeSumEven()
        );

        toMapInputField = createMethodPanelWithField(panel,
                "6. Преобразование в Map (toMap):",
                "Слова через запятую (например: cat,dog,cow,mouse):",
                "Преобразовать в Map",
                e -> executeToMap()
        );

        panel.add(Box.createVerticalGlue());

        JPanel clearPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton clearButton = new JButton("Очистить все поля и вывод");
        clearButton.addActionListener(e -> {
            averageInputField.setText("");
            prefixInputField.setText("");
            uniqueSquaresInputField.setText("");
            lastElementInputField.setText("");
            sumEvenInputField.setText("");
            toMapInputField.setText("");
            outputArea.clear();
            outputArea.appendText("Все поля очищены\n\n");
        });
        clearPanel.add(clearButton);

        panel.add(clearPanel);

        return panel;
    }

    private JPanel createOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        outputArea = new TextOutputArea();
        panel.add(outputArea, BorderLayout.CENTER);

        return panel;
    }

    private JTextField createMethodPanelWithField(JPanel parentPanel,
                                                  String title,
                                                  String labelText,
                                                  String buttonText,
                                                  ActionListener action) {
        JPanel methodPanel = new JPanel();
        methodPanel.setLayout(new BoxLayout(methodPanel, BoxLayout.Y_AXIS));
        methodPanel.setBorder(BorderFactory.createTitledBorder(title));
        methodPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JLabel label = new JLabel(labelText);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel inputButtonPanel = new JPanel(new BorderLayout(5, 0));
        JTextField textField = new JTextField();
        JButton button = new JButton(buttonText);
        button.addActionListener(action);

        inputButtonPanel.add(textField, BorderLayout.CENTER);
        inputButtonPanel.add(button, BorderLayout.EAST);

        methodPanel.add(label);
        methodPanel.add(Box.createVerticalStrut(5));
        methodPanel.add(inputButtonPanel);

        parentPanel.add(methodPanel);
        parentPanel.add(Box.createVerticalStrut(5));

        return textField;
    }

    private List<Integer> parseIntegers(String input) {
        if (input.trim().isEmpty()) {
            return Collections.emptyList();
        }
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректный формат чисел. Используйте: 1,2,3,4,5");
        }
    }

    private List<String> parseStrings(String input) {
        if (input.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    private int[] parseIntArray(String input) {
        List<Integer> list = parseIntegers(input);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    private void executeAverage() {
        try {
            String input = averageInputField.getText().trim();
            List<Integer> numbers = parseIntegers(input);

            outputArea.appendText("Метод average():\n");
            outputArea.appendText("Входные данные: " + numbers + "\n");

            double result = StreamAPI.average(numbers);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе average(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }

    private void executeAddPrefix() {
        try {
            String input = prefixInputField.getText().trim();
            List<String> strings = parseStrings(input);

            outputArea.appendText("Метод addPrefix():\n");
            outputArea.appendText("Входные данные: " + strings + "\n");

            List<String> result = StreamAPI.addPrefix(strings);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе addPrefix(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }

    private void executeUniqueSquares() {
        try {
            String input = uniqueSquaresInputField.getText().trim();
            List<Integer> numbers = parseIntegers(input);

            outputArea.appendText("Метод uniqueSquares():\n");
            outputArea.appendText("Входные данные: " + numbers + "\n");

            List<Integer> result = StreamAPI.uniqueSquares(numbers);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе uniqueSquares(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }

    private void executeLastElement() {
        try {
            String input = lastElementInputField.getText().trim();
            List<String> elements = parseStrings(input);

            outputArea.appendText("Метод last():\n");
            outputArea.appendText("Входные данные: " + elements + "\n");

            Object result = StreamAPI.last(elements);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе last(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }

    private void executeSumEven() {
        try {
            String input = sumEvenInputField.getText().trim();
            int[] numbers = parseIntArray(input);

            outputArea.appendText("Метод sumEven():\n");
            outputArea.appendText("Входные данные: " + Arrays.toString(numbers) + "\n");

            int result = StreamAPI.sumEven(numbers);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе sumEven(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }

    private void executeToMap() {
        try {
            String input = toMapInputField.getText().trim();
            List<String> strings = parseStrings(input);

            outputArea.appendText("Метод toMap():\n");
            outputArea.appendText("Входные данные: " + strings + "\n");

            Map<Character, String> result = StreamAPI.toMap(strings);
            outputArea.appendText("Результат: " + result + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");

        } catch (Exception e) {
            outputArea.appendText("Ошибка в методе toMap(): " + e.getMessage() + "\n");
            outputArea.appendText("-".repeat(50) + "\n\n");
        }
    }
}