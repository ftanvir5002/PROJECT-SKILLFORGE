package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.text.*;

public class RoleSelectionFrame extends JFrame {

    String username;
    String password;

    public RoleSelectionFrame(String username, String password) {
        this.username = username;
        this.password = password;
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Role");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel title = new JLabel("Select your role");
        title.setBounds(600, 80, 600, 60);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 36));

        // ===== CLIENT DESCRIPTION =====
        JTextPane clientDesc = new JTextPane();
        clientDesc.setText(ant.clIntro);
        clientDesc.setBounds(510, 215, 700, 100);
        clientDesc.setEditable(false);
        clientDesc.setOpaque(false);
        clientDesc.setForeground(fc);
        clientDesc.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== CLIENT BUTTON =====
        SFGButton clientBtn = new SFGButton(
                15, // radius
                fc, // border color
                bgc, // normal color
                fc, // hover color
                fc.darker(), // click color
                "Client"
        );

        clientBtn.btnText.setBounds(0, -27, 200, 200);
        clientBtn.setBounds(280, 200, 200, 150);

        clientBtn.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                try {
                    // Save account
                    AccountManager.saveAccount("CL", username, password);
                    new AddClientDescription(username);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "File load error");
                }
            }
        });

        // ===== FREELANCER DESCRIPTION =====
        JTextPane freelancerDesc = new JTextPane();
        freelancerDesc.setText(ant.flIntro);
        freelancerDesc.setBounds(510, 515, 700, 100);
        freelancerDesc.setEditable(false);
        freelancerDesc.setOpaque(false);
        freelancerDesc.setForeground(fc);
        freelancerDesc.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== FREELANCER BUTTON =====
        SFGButton freelancerBtn = new SFGButton(
                15, // radius
                fc, // border color
                bgc, // normal color
                fc, // hover color
                fc.darker(), // click color
                "Freelancer"
        );

        freelancerBtn.btnText.setBounds(-50, 57, 300, 29);
        freelancerBtn.setBounds(280, 500, 200, 150);

        freelancerBtn.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                try {
                    // Save account
                    AccountManager.saveAccount("FL", username, password);
                    new AddFreelancerDescription(username);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "File load error");
                }
            }
        });

        // ===== ADDING EVERYTHING =====
        add(title);
        add(clientDesc);
        add(clientBtn);
        add(freelancerDesc);
        add(freelancerBtn);

        setVisible(true);
    }
}
