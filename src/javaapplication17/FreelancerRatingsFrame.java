package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class FreelancerRatingsFrame extends JFrame {

    public FreelancerRatingsFrame(String freelancerUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("My Ratings");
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
                new FreelancerDashboardFrame(freelancerUsername);
            }
        });

        // ===== TITLE =====
        JLabel title = new JLabel("My Ratings");
        title.setBounds(130, 50, 800, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 32));

        // ===== PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        try {
            List<Map<String, String>> ratings
                    = RatingManager.loadRatingsForFreelancer(freelancerUsername);

            if (ratings.isEmpty()) {
                JLabel none = new JLabel("No ratings yet.");
                none.setBounds(40, 20, 600, 40);
                none.setForeground(fc);
                none.setFont(new Font("Monospaced", Font.PLAIN, 20));
                panel.add(none);
                panel.setPreferredSize(new Dimension(1550, 100));

            } else {
                // Compute average
                int total = 0;
                for (Map<String, String> r : ratings) {
                    total += Integer.parseInt(r.getOrDefault("stars", "0"));
                }
                double avg = (double) total / ratings.size();

                JLabel avgLbl = new JLabel(String.format(
                        "Average Rating: %.1f / 5.0  (%d review%s)",
                        avg, ratings.size(), ratings.size() == 1 ? "" : "s"));
                avgLbl.setBounds(40, 10, 900, 40);
                avgLbl.setForeground(fc);
                avgLbl.setFont(new Font("Monospaced", Font.BOLD, 18));
                panel.add(avgLbl);

                int yPos = 65;

                for (Map<String, String> r : ratings) {
                    String client = r.getOrDefault("client", "N/A");
                    String jobTitle = r.getOrDefault("jobTitle", "N/A");
                    int stars = Integer.parseInt(r.getOrDefault("stars", "0"));
                    String review = r.getOrDefault("review", "");

                    // Build star string
                    StringBuilder starStr = new StringBuilder();
                    for (int i = 0; i < 5; i++) {
                        starStr.append(i < stars ? "★" : "☆");
                    }

                    SFGBox card = new SFGBox(15, fc, bgc);
                    card.setBounds(10, yPos, 1510, 140);
                    card.setLayout(null);

                    JLabel starsLbl = new JLabel(starStr.toString() + "  (" + stars + "/5)");
                    starsLbl.setBounds(20, 10, 400, 35);
                    starsLbl.setForeground(fc);
                    starsLbl.setFont(new Font("Monospaced", Font.BOLD, 22));

                    JLabel clientLbl = new JLabel("From: " + client + "   |   Job: " + jobTitle);
                    clientLbl.setBounds(20, 50, 1100, 28);
                    clientLbl.setForeground(fc);
                    clientLbl.setFont(new Font("Monospaced", Font.PLAIN, 15));

                    JLabel reviewLbl = new JLabel("<html>" + review + "</html>");
                    reviewLbl.setBounds(20, 83, 1460, 45);
                    reviewLbl.setForeground(fc);
                    reviewLbl.setFont(new Font("Monospaced", Font.PLAIN, 14));

                    card.add(starsLbl);
                    card.add(clientLbl);
                    card.add(reviewLbl);
                    panel.add(card);

                    yPos += 160;
                }

                panel.setPreferredSize(new Dimension(1550, yPos + 20));
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error loading ratings: " + ex.getMessage());
        }

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBounds(25, 120, 1550, 700);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(bgc);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        add(backBtn);
        add(title);
        add(scroll);

        setVisible(true);
    }
}
