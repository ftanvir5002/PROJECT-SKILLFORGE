package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.swing.*;

public class AddClientDescription extends JFrame {

    private String username;

    public AddClientDescription(String username) throws IOException{
        this.username = username;
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        // ===== TITLE =====
        JLabel title = new JLabel("Add your description");
        title.setBounds(600, 30, 600, 60);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 36));

        setTitle("Role");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== CLIENT DESCRIPTION FIELD =====
        SFGTFNonCentered clientDesc = new SFGTFNonCentered(15, "  Add your description");
        clientDesc.setBounds(35, 130, 1530, 660);
        clientDesc.setBackground(bgc);
        clientDesc.setForeground(fc);

        // ===== SUBMIT BUTTON =====
        SFGButton submitBtn = new SFGButton(
                10,
                fc,
                bgc,
                fc,
                fc.darker(),
                "Submit"
        );
        submitBtn.setBounds(35, 100, 100, 20);
        submitBtn.btnText.setBounds(0, 0, 100, 20);

        submitBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                String clientDescScript = clientDesc.getText().trim();
                String clientUsername = username;

                try {
                    ClientProfileManager.saveAccount(clientUsername, clientDescScript, 0, 0);

                    JOptionPane.showMessageDialog(null, "Description saved successfully!");

                    dispose();
                    new ClientDashboardFrame(username);
                    
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving description: " + ex.getMessage());
                }

            }
        });

        // ===== ADDING EVERYTHING =====
        add(title);
        add(submitBtn);
        add(clientDesc);

        setVisible(true);
    }

}
