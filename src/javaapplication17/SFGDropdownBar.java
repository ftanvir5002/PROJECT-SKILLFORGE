package javaapplication17;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class SFGDropdownBar extends JPanel {

    private JButton mainBtn;
    private JPopupMenu popup;
    private String selectedValue = "Select Category";
    AttributesAndTexts ant = new AttributesAndTexts();

    public SFGDropdownBar(Map<String, String[]> categories, int radius) {
        setLayout(null);
        setOpaque(false);

        // ===== MAIN BUTTON =====
        mainBtn = new JButton("Select Category  v");
        mainBtn.setBackground(Color.decode(ant.bgColor));
        mainBtn.setForeground(Color.decode(ant.chColor));
        mainBtn.setFont(new Font("Monospaced", Font.PLAIN, 14));
        mainBtn.setFocusable(false);
        mainBtn.setBounds(0, 0, 250, 35);
        mainBtn.setBorder(new LineBorder(Color.decode(ant.chColor), 1));
        mainBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // ===== POPUP MENU =====
        popup = new JPopupMenu();
        popup.setBackground(Color.decode(ant.bgColor));
        

        // ===== BUILD MENU ITEMS =====
        for (String category : categories.keySet()) {
            JMenu categoryMenu = new JMenu(category);
            categoryMenu.setBackground(Color.decode(ant.bgColor));
            categoryMenu.setForeground(Color.decode(ant.chColor));
            categoryMenu.setFont(new Font("Monospaced", Font.PLAIN, 14));

            // ===== ADDING SUBCATEGORIES =====
            for (String sub : categories.get(category)) {
                JMenuItem subItem = new JMenuItem(sub);
                subItem.setBackground(Color.decode(ant.bgColor));
                subItem.setForeground(Color.decode(ant.chColor));
                subItem.setFont(new Font("Monospaced", Font.PLAIN, 13));

                // When subcategory clicked update button text
                subItem.addActionListener(e -> {
                    selectedValue = category + " > " + sub;
                    mainBtn.setText(selectedValue + "  v");
                });

                categoryMenu.add(subItem);
            }

            popup.add(categoryMenu);
        }

        // ===== SHOW POPUP ON CLICK =====
        mainBtn.addActionListener(e -> {
            popup.show(mainBtn, 0, mainBtn.getHeight());
        });

        add(mainBtn);
        setPreferredSize(new Dimension(250, 35));
        // Get selected value
    }
    public String getSelectedValue() {
        return selectedValue;
    }
}
