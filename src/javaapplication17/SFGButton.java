package javaapplication17;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SFGButton extends JPanel {

    private int radius;
    private Color borderColor;
    private Color normalColor;
    private Color hoverColor;
    private Color clickColor;
    public JLabel btnText;

    public SFGButton(int radius, Color borderColor, Color normalColor, Color hoverColor, Color clickColor, String text) {
        this.radius      = radius;
        this.borderColor = borderColor;
        this.normalColor = normalColor;
        this.hoverColor  = hoverColor;
        this.clickColor  = clickColor;
        setOpaque(false);
        setLayout(null);
        setBackground(normalColor);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        AttributesAndTexts ant1 = new AttributesAndTexts();
        
        // ===== TEXT ATTRIBUTES =====
        btnText = new JLabel(text); // ← use passed text instead of hardcoded "Login"
        btnText.setBounds(-24, -10, 200, 45); // ← relative to panel, not frame
        btnText.setHorizontalAlignment(SwingConstants.CENTER);
        btnText.setVerticalAlignment(SwingConstants.CENTER);
        btnText.setForeground(Color.decode(ant1.chColor));
        btnText.setFont(new Font("Monospaced", Font.BOLD, 16));
        btnText.setOpaque(false);
        add(btnText); // ← was missing

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
                btnText.setForeground(normalColor);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
                btnText.setForeground(hoverColor);
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(clickColor);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(hoverColor);
                repaint();
            }
        });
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
