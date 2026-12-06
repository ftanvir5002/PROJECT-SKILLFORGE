package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class ChatFrame extends JFrame {

    private JPanel messagesPanel;
    private JScrollPane scrollPane;

    public ChatFrame(String username,
            String role,
            String jobTitle,
            String otherUser) {

        AttributesAndTexts ant = new AttributesAndTexts();

        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Chat - " + otherUser);

        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== FIND CLIENT + FREELANCER =====
        String client;
        String freelancer;

        if (role.equals("client")) {
            client = username;
            freelancer = otherUser;
        } else {
            freelancer = username;
            client = otherUser;
        }

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(
                15,
                fc,
                bgc,
                fc,
                fc.darker(),
                "<"
        );

        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);

        backBtn.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new MessagesFrame(username, role);
            }
        });

        // ===== TITLE =====
        JLabel title = new JLabel(otherUser);

        title.setBounds(70, 15, 900, 30);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 24));

        // ===== JOB LABEL =====
        JLabel jobLbl = new JLabel("Job: " + jobTitle);

        jobLbl.setBounds(70, 45, 1000, 25);
        jobLbl.setForeground(fc.darker());
        jobLbl.setFont(new Font("Monospaced", Font.PLAIN, 15));

        // ===== CHAT PANEL =====
        messagesPanel = new JPanel();

        messagesPanel.setLayout(null);
        messagesPanel.setBackground(bgc);

        loadMessages(
                username,
                client,
                freelancer,
                jobTitle,
                fc,
                bgc
        );

        // ===== SCROLL PANE =====
        scrollPane = new JScrollPane(messagesPanel);

        scrollPane.setBounds(20, 90, 1540, 650);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getViewport().setBackground(bgc);

        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        // ===== INPUT FIELD =====
        JTextArea input = new JTextArea();

        input.setBounds(20, 760, 1320, 70);

        input.setBackground(bgc);
        input.setForeground(fc);

        input.setCaretColor(fc);

        input.setFont(new Font("Monospaced", Font.PLAIN, 16));

        input.setBorder(BorderFactory.createLineBorder(fc, 2));

        input.setLineWrap(true);
        input.setWrapStyleWord(true);

        // ===== SEND BUTTON =====
        SFGButton sendBtn = new SFGButton(
                15,
                fc,
                bgc,
                fc,
                fc.darker(),
                "Send"
        );

        sendBtn.setBounds(1370, 760, 190, 70);
        sendBtn.btnText.setBounds(0, 0, 190, 70);

        sendBtn.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                String msg = input.getText().trim();

                if (msg.isEmpty()) {
                    return;
                }

                try {

                    MessageManager.sendMessage(
                            jobTitle,
                            client,
                            freelancer,
                            username,
                            msg
                    );

                    input.setText("");

                    messagesPanel.removeAll();

                    loadMessages(
                            username,
                            client,
                            freelancer,
                            jobTitle,
                            fc,
                            bgc
                    );

                    messagesPanel.revalidate();
                    messagesPanel.repaint();

                    JScrollBar vertical =
                            scrollPane.getVerticalScrollBar();

                    vertical.setValue(vertical.getMaximum());

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Error sending message: "
                            + ex.getMessage()
                    );
                }
            }
        });

        // ===== ADD EVERYTHING =====
        add(backBtn);

        add(title);
        add(jobLbl);

        add(scrollPane);

        add(input);
        add(sendBtn);

        setVisible(true);
    }

    // =========================================================
    // LOAD MESSAGES
    // =========================================================
    private void loadMessages(
            String username,
            String client,
            String freelancer,
            String jobTitle,
            Color fc,
            Color bgc) {

        int y = 20;

        try {

            java.util.List<Map<String, String>> messages
                    = MessageManager.loadChat(
                            jobTitle,
                            client,
                            freelancer
                    );

            for (Map<String, String> msg : messages) {

                String sender = msg.get("sender");
                String text = msg.get("message");

                boolean mine = sender.equals(username);

                JTextArea bubble = new JTextArea(text);

                bubble.setLineWrap(true);
                bubble.setWrapStyleWord(true);

                bubble.setEditable(false);

                bubble.setFont(
                        new Font("Monospaced", Font.PLAIN, 15)
                );

                bubble.setForeground(fc);

                bubble.setBackground(bgc);

                bubble.setBorder(
                        BorderFactory.createLineBorder(fc, 2)
                );

                int width = 500;

                int height = Math.max(
                        60,
                        text.length() / 2
                );

                if (mine) {

                    bubble.setBounds(
                            1000,
                            y,
                            width,
                            height
                    );

                } else {

                    bubble.setBounds(
                            40,
                            y,
                            width,
                            height
                    );
                }

                messagesPanel.add(bubble);

                y += height + 20;
            }

            messagesPanel.setPreferredSize(
                    new Dimension(1500, y + 50)
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error loading chat: "
                    + ex.getMessage()
            );
        }
    }
}