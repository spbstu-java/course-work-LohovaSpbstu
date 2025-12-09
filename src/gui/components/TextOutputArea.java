package gui.components;

import javax.swing.*;
import java.awt.*;

public class TextOutputArea extends JScrollPane {
    private JTextArea textArea;

    public TextOutputArea() {
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 13));

        setViewportView(textArea);
        setPreferredSize(new Dimension(600, 500));
        setBorder(BorderFactory.createTitledBorder("Вывод"));
    }

    public void appendText(String text) {
        textArea.append(text);
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }

    public void clear() {
        textArea.setText("");
    }

    public String getText() {
        return textArea.getText();
    }
}