package javaapplication17;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class ClientMessagesListFrame extends JFrame {

    public ClientMessagesListFrame(String clientUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();

        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Messages");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== BACK BUTTON =====
        SFGButton backBtn
                = new SFGButton(15, fc, bgc, fc, fc.darker(), "<");

        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);

        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                dispose();
                new ClientDashboardFrame(clientUsername);
            }
        });

        add(backBtn);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        int yPos = 10;

        try {

            List<Map<String, String>> proposals
                    = ProposalManager.loadProposalsByClient(clientUsername);

            for (Map<String, String> p : proposals) {

                String status = p.get("status");

                if (!status.equals("accepted")) {
                    continue;
                }

                String freelancer = p.get("freelancer");
                String jobTitle = p.get("jobTitle");

                SFGBox card
                        = new SFGBox(15, fc, bgc);

                card.setBounds(10, yPos, 1500, 100);
                card.setLayout(null);

                JLabel name
                        = new JLabel("Freelancer: " + freelancer);

                name.setBounds(20, 15, 500, 30);
                name.setForeground(fc);
                name.setFont(
                        new Font("Monospaced", Font.BOLD, 18)
                );

                JLabel job
                        = new JLabel("Job: " + jobTitle);

                job.setBounds(20, 50, 700, 30);
                job.setForeground(fc);

                SFGButton openBtn
                        = new SFGButton(
                                10,
                                fc,
                                bgc,
                                fc,
                                fc.darker(),
                                "Open Chat"
                        );

                openBtn.setBounds(1300, 30, 150, 40);
                openBtn.btnText.setBounds(0, 0, 150, 40);

                openBtn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        dispose();
                        new ChatFrame(
                                clientUsername,
                                "client",
                                jobTitle,
                                freelancer
                        );
                    }
                });

                card.add(name);
                card.add(job);
                card.add(openBtn);

                panel.add(card);

                yPos += 120;
            }

            panel.setPreferredSize(
                    new Dimension(1550, yPos + 20)
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error loading messages!"
            );
        }

        JScrollPane scrollPane
                = new JScrollPane(panel);

        scrollPane.setBounds(25, 60, 1540, 760);

        add(scrollPane);

        setVisible(true);
    }
}
