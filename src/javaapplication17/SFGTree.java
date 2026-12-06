package javaapplication17;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class SFGTree extends JScrollPane{
    private JTree tree;

    public SFGTree(DefaultMutableTreeNode root, Color bgColor, Color textColor, Font font) {
        
        tree = new JTree(root);
        tree.setBackground(bgColor);
        tree.setForeground(textColor);
        tree.setFont(font);
        tree.setRowHeight(25);
        
        tree.setCellRenderer(new javax.swing.tree.DefaultTreeCellRenderer() {
            @Override
            public java.awt.Component getTreeCellRendererComponent(JTree tree, Object value,boolean selected, boolean expanded,
                                                                   boolean leaf, int row, boolean hasFocus) {

                super.getTreeCellRendererComponent(tree, value, selected, expanded, leaf, row, hasFocus);

                setBackgroundNonSelectionColor(bgColor);
                setBackgroundSelectionColor(bgColor.darker());
                setTextNonSelectionColor(textColor);
                setTextSelectionColor(textColor);

                return this;
            }
        });

        setViewportView(tree);
        setBorder(BorderFactory.createLineBorder(textColor, 1));
        getViewport().setBackground(bgColor);
        setBackground(bgColor);
    }
    
    public JTree getTree() {
        return tree;
    }
}
