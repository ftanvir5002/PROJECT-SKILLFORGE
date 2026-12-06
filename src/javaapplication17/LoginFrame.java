package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;
import java.io.*;
import javax.swing.text.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        LoginFrame self = this;
        AttributesAndTexts ant = new AttributesAndTexts();

        Image icon = Toolkit.getDefaultToolkit().getImage(ant.logoImg);
        setIconImage(icon);

        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        // ===== TITLE =====
        JLabel label = new JLabel(ant.title);
        label.setBounds(542, 80, 600, 60);
        label.setForeground(fc);
        try {
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, new File(ant.BRfont));
            customFont = customFont.deriveFont(48f);
            label.setFont(customFont);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ===== DESCRIPTION =====
        JTextPane desc = new JTextPane();
        desc.setText(ant.intro);
        desc.setBounds(430, 150, 700, 100);
        desc.setEditable(false);
        desc.setOpaque(false);
        desc.setForeground(fc);
        desc.setFont(new Font("Monospaced", Font.PLAIN, 18));
        SimpleAttributeSet center = new SimpleAttributeSet();
        StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
        desc.getStyledDocument().setParagraphAttributes(0, desc.getDocument().getLength(), center, false);

        // ===== MOTTO DESCRIPTION =====
        JTextPane mottoDesc = new JTextPane();
        mottoDesc.setText(ant.motto);
        mottoDesc.setBounds(50, 710, 1500, 50);
        mottoDesc.setEditable(false);
        mottoDesc.setOpaque(false);
        mottoDesc.setForeground(fc);
        try {
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, new File(ant.BRfont));
            customFont = customFont.deriveFont(24f);
            mottoDesc.setFont(customFont);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ===== USERNAME TEXT FIELD =====
        UsernameTextField userField = new UsernameTextField(20, "  Username");
        userField.setBackground(Color.decode(ant.chColor));
        userField.setBounds(624, 330, 300, 30);

        // ===== PASSWORD TEXT FIELD =====
        PasswordTextField passField = new PasswordTextField(20, "  Password");
        passField.setBackground(Color.decode(ant.chColor));
        passField.setBounds(624, 400, 300, 30);

        // ===== LOGIN BUTTON =====
        SFGButton loginBtn = new SFGButton(
                15,
                fc,
                bgc,
                fc,
                fc.darker(),
                "Login"
        );
        loginBtn.setBounds(696, 500, 150, 29);
        loginBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                SwingUtilities.invokeLater(() -> {
                    String username = userField.getText().trim();
                    String password = passField.getPassword2().trim();

                    if (username.isEmpty() || password.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill in all fields!");
                        return;
                    }

                    try {
                        // ===== CHECK ADMIN FIRST =====
                        java.util.Map<String, String> adminInfo =
                                AdminManager.login(username, password);
                        if (adminInfo != null) {
                            JOptionPane.showMessageDialog(null, "Login successful!");
                            self.dispose();
                            new AdminDashboardFrame(username);
                            return;
                        }

                        if (AccountManager.login(username, password)) {

                            try (BufferedReader br = new BufferedReader(new FileReader("accounts.txt"))) {

                                String line;

                                while ((line = br.readLine()) != null) {

                                    String[] parts = line.trim().split(",");

                                    // identifier, username, password
                                    if (parts.length == 3) {

                                        String identifier = parts[0];
                                        String savedUsername = parts[1];
                                        String savedPassword = parts[2];

                                        
                                        if (savedUsername.equals(username)
                                                && savedPassword.equals(password)) {

                                            JOptionPane.showMessageDialog(null, "Login successful!");

                                            self.dispose();

                                            if (identifier.equals("CL")) {
                                                new ClientDashboardFrame(username);
                                            } else if (identifier.equals("FL")) {
                                                new FreelancerDashboardFrame(username);
                                            }

                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid username or password!");
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null, "Error reading accounts: " + ex.getMessage());
                    }
                });
            }
        });

        // ===== CREATE ACCOUNT BUTTON =====
        ClickableLabel createAccount = new ClickableLabel("Create an Account", fc);
        createAccount.setBounds(842, 605, 200, 10);
        createAccount.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                self.dispose();
                new CreateAccountFrame();
            }
        });

        // ===== LOGIN BOX =====
        SFGBox box1 = new SFGBox(15, fc, bgc);
        box1.setBounds(595, 300, 360, 300);

        // ===== FOOTER =====
        JLabel pow = new JLabel(ant.devCred);
        pow.setBounds(1183, 2, 900, 30);
        pow.setForeground(fc);

        // ===== FRAME SETUP =====
        setTitle(ant.title);
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== ADDING EVERYTHING =====
        add(label);
        add(desc);
        add(pow);
        add(userField);
        add(passField);
        add(loginBtn);
        add(createAccount);
        add(mottoDesc);
        add(box1);

        setVisible(true);
    }
}
