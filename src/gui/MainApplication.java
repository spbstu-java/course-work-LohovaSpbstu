package gui;

import gui.panels.Lab1Panel;
import gui.panels.Lab2Panel;
import gui.panels.Lab3Panel;
import gui.panels.Lab4Panel;

import javax.swing.*;
import java.awt.*;

public class MainApplication extends JFrame {
    public MainApplication() {
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Курсовая работа - Лабораторные работы 1-4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(800, 600));

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Лабораторная 1 - Герой", new Lab1Panel());
        tabbedPane.addTab("Лабораторная 2 - Аннотации", new Lab2Panel());
        tabbedPane.addTab("Лабораторная 3 - Переводчик", new Lab3Panel());
        tabbedPane.addTab("Лабораторная 4 - Stream API", new Lab4Panel());

        add(tabbedPane);
        pack();
        setLocationRelativeTo(null); // Центрируем окно
    }

    private JPanel createPlaceholderPanel(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel(text + " - в разработке", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}