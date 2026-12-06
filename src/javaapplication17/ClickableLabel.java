package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ClickableLabel extends JLabel{

    public ClickableLabel(String text, Color textColor) {
        setText(text);
        setForeground(textColor);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setForeground(textColor.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setText(text);
                setForeground(textColor);
            }
        });
    }
}
