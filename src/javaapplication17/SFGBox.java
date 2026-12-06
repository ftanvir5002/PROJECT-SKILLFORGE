package javaapplication17;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SFGBox extends JPanel{
    private int radius;
    private Color borderColor;
    private Color normalColor;

    public SFGBox(int radius, Color borderColor, Color backgroundColor) {
        this.radius = radius;
        this.borderColor = borderColor;
        this.normalColor = backgroundColor;
        setOpaque(false);
        setLayout(null);
        setBackground(backgroundColor);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(getBackground());
        g.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        g.setColor(borderColor);
        g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
    }
}
