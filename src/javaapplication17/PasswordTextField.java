package javaapplication17;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class PasswordTextField extends JPasswordField {

    private int radius;
    private String placeholder;
    private boolean isVisible = false;
    private JLabel toggleBtn;
    AttributesAndTexts ant2 = new AttributesAndTexts();

    public PasswordTextField(int radius, String placeholder) {
        this.radius = radius;
        this.placeholder = placeholder;
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        ImageIcon showIcon = new ImageIcon("ShowPass.png");
        ImageIcon hideIcon = new ImageIcon("HidePass.png");

        Image showImg = showIcon.getImage().getScaledInstance(27, 20, Image.SCALE_SMOOTH);
        Image hideImg = hideIcon.getImage().getScaledInstance(27, 20, Image.SCALE_SMOOTH);

        ImageIcon showScaled = new ImageIcon(showImg);
        ImageIcon hideScaled = new ImageIcon(hideImg);

        toggleBtn = new JLabel(showScaled);
        toggleBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        toggleBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isVisible = !isVisible;

                if (isVisible) {
                    setEchoChar((char) 0); // ← show password
                    toggleBtn.setIcon(hideScaled);
                } else {
                    setEchoChar('\u2022'); // ← hide password (bullet)
                    toggleBtn.setIcon(showScaled);
                }
            }
        });

        setLayout(new BorderLayout());
        add(toggleBtn, BorderLayout.EAST);

    }

    public void setPlaceholder(String text) {
        this.placeholder = text;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        super.paintComponent(g);
        
        if (getText().isEmpty() && !isFocusOwner()) {
            g2.setColor(Color.GRAY);
            g2.setFont(getFont().deriveFont(Font.ITALIC));
            FontMetrics fm = g2.getFontMetrics();
            int x = getInsets().left;
            int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(placeholder, x, y);
        }
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.decode(ant2.bgColor));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

    }

    public String getPassword2() {
        return new String(getPassword());
    }
}
