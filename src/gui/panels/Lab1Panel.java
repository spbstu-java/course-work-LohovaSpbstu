package gui.panels;

import Lab1.Hero.Hero;
import Lab1.MovingType.*;
import gui.components.TextOutputArea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab1Panel extends JPanel {
    private Hero hero;
    private TextOutputArea outputArea;
    private JComboBox<String> movementComboBox;

    public Lab1Panel() {
        hero = new Hero();
        initializeGUI();
    }

    private void initializeGUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlPanel = createControlPanel();

        outputArea = new TextOutputArea();

        add(controlPanel, BorderLayout.NORTH);
        add(outputArea, BorderLayout.CENTER);

        outputArea.appendText("Добро пожаловать в лабораторную работу 1!\n");
        outputArea.appendText("Герой создан. Выберите способ перемещения.\n\n");
    }

    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Управление героем"));

        JLabel label = new JLabel("Способ перемещения:");
        String[] movements = {
                "Пешком",
                "На лошади",
                "На машине",
                "Лететь"
        };

        movementComboBox = new JComboBox<>(movements);

        JButton executeButton = new JButton("Выполнить перемещение");
        executeButton.addActionListener(new ExecuteButtonListener());

        JButton clearButton = new JButton("Очистить вывод");
        clearButton.addActionListener(e -> outputArea.clear());

        panel.add(label);
        panel.add(movementComboBox);
        panel.add(executeButton);
        panel.add(clearButton);

        return panel;
    }

    private class ExecuteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int choice = movementComboBox.getSelectedIndex();

            outputArea.appendText("Вы выбрали: " + movementComboBox.getSelectedItem() + "\n");

            try {
                switch (choice) {
                    case 0:
                        hero.setMoving(new OnFootMove());
                        break;
                    case 1:
                        hero.setMoving(new HorseMove());
                        break;
                    case 2:
                        hero.setMoving(new CarMove());
                        break;
                    case 3:
                        hero.setMoving(new FlightMove());
                        break;
                    default:
                        hero.setMoving(new OnFootMove());
                        outputArea.appendText("Движение по умолчанию: пешком\n");
                }

                outputArea.appendText("Герой перемещается: ");
                String moveResult = hero.move();
                outputArea.appendText(moveResult + "\n");
                outputArea.appendText("-".repeat(50) + "\n");

            } catch (Exception ex) {
                outputArea.appendText("Ошибка! " + ex.getMessage() + "\n");
                outputArea.appendText("-".repeat(50) + "\n");
            }
        }
    }
}