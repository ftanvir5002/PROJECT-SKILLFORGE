package javaapplication17;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.swing.*;

public class CreateAccountFrame extends JFrame {

    public CreateAccountFrame() {
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Create Account");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel title = new JLabel("Create Account");
        title.setBounds(625, 80, 600, 60);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 36));

        // ===== USERNAME TEXT FIELD =====
        UsernameTextField userField = new UsernameTextField(20, "  Username");
        userField.setBackground(Color.decode(ant.chColor));
        userField.setBounds(628, 330, 300, 30);

        // ===== PASSWORD TEXT FIELD =====
        PasswordTextField passField = new PasswordTextField(20, "  Password");
        passField.setBackground(Color.decode(ant.chColor));
        passField.setBounds(628, 400, 300, 30);

        // ===== CONFIRM PASSWORD TEXT FIELD =====
        PasswordTextField confirmPassField = new PasswordTextField(20, "  Confirm Password");
        confirmPassField.setBackground(Color.decode(ant.chColor));
        confirmPassField.setBounds(628, 470, 300, 30);

        // ===== Create Account Box =====
        SFGBox box2 = new SFGBox(15, fc, bgc);
        box2.setBounds(599, 300, 360, 330);

        // ===== REGISTER BUTTON =====
        SFGButton regBtn = new SFGButton(
                15, // radius
                fc, // border color
                bgc, // normal color
                fc, // hover color
                fc.darker(), // click color
                "Register"
        );

        regBtn.setBounds(700, 550, 150, 29);

        // ===== REGISTRY FUNCTIONS =====
        regBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String username = userField.getText().trim();
                String password = passField.getPassword2().trim();
                String confirm = confirmPassField.getPassword2().trim();

                // Check fields are not empty
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields!");
                    return;
                }

                // Check passwords match
                if (!password.equals(confirm)) {
                    JOptionPane.showMessageDialog(null, "Passwords do not match!");
                    return;
                }

                try {
                    // Check username is not an admin username
                    if (AdminManager.isAdminUsername(username)) {
                        JOptionPane.showMessageDialog(null,
                                "An account cannot be created with this username!");
                        return;
                    }

                    // Check username not already taken
                    if (AccountManager.usernameExists(username)) {
                        JOptionPane.showMessageDialog(null, "Username already exists!");
                        return;
                    }

                    JOptionPane.showMessageDialog(null, "Account created successfully!");
                    dispose();
                    new RoleSelectionFrame(username, password);

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving account: " + ex.getMessage());
                }
            }
        });

        // ===== CREATE ACCOUNT BUTTON =====
        ClickableLabel login = new ClickableLabel("Return to login", fc);
        login.setBounds(870, 632, 100, 13);
        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        // ===== Adding Everything =====
        add(title);
        add(userField);
        add(passField);
        add(confirmPassField);
        add(regBtn);
        add(box2);
        add(login);

        setVisible(true);
    }
}
