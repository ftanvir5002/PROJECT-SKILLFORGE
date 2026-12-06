package javaapplication17;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class MessagesFrame extends JFrame {

    private String username;
    private String role;

    public MessagesFrame(String username, String role) {

        this.username = username;
        this.role = role;

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Messages");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "<");
        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);

        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                if (role.equals("client")) {
                    new ClientDashboardFrame(username);
                } else {
                    new FreelancerDashboardFrame(username);
                }
            }
        });

        // ===== TITLE =====
        JLabel title = new JLabel("Messages");
        title.setBounds(130, 50, 800, 50);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        try {
            List<Map<String, String>> chats
                    = MessageManager.loadConversations(username, role);

            if (chats.isEmpty()) {
                JLabel empty = new JLabel("No messages yet.");
                empty.setBounds(40, 20, 400, 30);
                empty.setForeground(fc);
                empty.setFont(new Font("Monospaced", Font.PLAIN, 18));
                panel.add(empty);
                panel.setPreferredSize(new Dimension(1500, 100));

            } else {

                int y = 10;

                for (Map<String, String> chat : chats) {

                    String jobTitle = chat.get("jobTitle");
                    String otherUser = chat.get("otherUser");
                    String lastMsg = chat.get("lastMessage");

                    SFGBox box = new SFGBox(15, fc, bgc);
                    box.setBounds(20, y, 1500, 100);
                    box.setLayout(null);

                    JLabel jobLbl = new JLabel("Job: " + jobTitle);
                    jobLbl.setBounds(20, 10, 800, 30);
                    jobLbl.setForeground(fc);
                    jobLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

                    JLabel userLbl = new JLabel("With: " + otherUser);
                    userLbl.setBounds(20, 45, 500, 25);
                    userLbl.setForeground(fc);
                    userLbl.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    JLabel msgLbl = new JLabel("Last: " + lastMsg);
                    msgLbl.setBounds(600, 45, 800, 25);
                    msgLbl.setForeground(fc.darker());
                    msgLbl.setFont(new Font("Monospaced", Font.PLAIN, 14));

                    SFGButton openBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "Open");
                    openBtn.setBounds(1350, 30, 120, 40);
                    openBtn.btnText.setBounds(0, 0, 120, 40);

                    openBtn.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            dispose();
                            new ChatFrame(
                                    username,
                                    role,
                                    jobTitle,
                                    otherUser
                            );
                        }
                    });

                    box.add(jobLbl);
                    box.add(userLbl);
                    box.add(msgLbl);
                    box.add(openBtn);

                    panel.add(box);

                    y += 120;
                }

                panel.setPreferredSize(new Dimension(1500, y + 20));
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error loading messages: " + ex.getMessage());
        }

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBounds(25, 120, 1550, 700);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(backBtn);
        add(title);
        add(scroll);

        setVisible(true);
    }
}
