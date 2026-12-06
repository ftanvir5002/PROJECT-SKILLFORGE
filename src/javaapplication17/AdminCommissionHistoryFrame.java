package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class AdminCommissionHistoryFrame extends JFrame {

    public AdminCommissionHistoryFrame(String adminUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Commission History");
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
                new AdminDashboardFrame(adminUsername);
            }
        });

        // ===== TITLE =====
        JLabel title = new JLabel("Commission History");
        title.setBounds(130, 50, 900, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 30));

        // ===== BREADCRUMB =====
        JLabel breadcrumb = new JLabel("Dashboard  >  Commission History");
        breadcrumb.setBounds(130, 15, 800, 30);
        breadcrumb.setForeground(fc);
        breadcrumb.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        try {
            List<Map<String, String>> commissions
                    = CommissionManager.loadCommissions(adminUsername);

            if (commissions.isEmpty()) {
                JLabel none = new JLabel("No commission records yet.");
                none.setBounds(40, 20, 700, 40);
                none.setForeground(fc);
                none.setFont(new Font("Monospaced", Font.PLAIN, 20));
                panel.add(none);
                panel.setPreferredSize(new Dimension(1550, 100));

            } else {
                // Compute running total
                double grandTotal = 0;
                for (Map<String, String> c : commissions) {
                    try {
                        grandTotal += Double.parseDouble(c.get("commission"));
                    } catch (Exception ignored) {
                    }
                }

                JLabel totalLbl = new JLabel(String.format(
                        "Total Earned:  $%.2f   (%d transaction%s)",
                        grandTotal, commissions.size(),
                        commissions.size() == 1 ? "" : "s"));
                totalLbl.setBounds(40, 10, 1000, 40);
                totalLbl.setForeground(fc);
                totalLbl.setFont(new Font("Monospaced", Font.BOLD, 18));
                panel.add(totalLbl);

                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy  HH:mm");

                int yPos = 65;

                for (Map<String, String> c : commissions) {
                    String client = c.getOrDefault("client", "N/A");
                    String freelancer = c.getOrDefault("freelancer", "N/A");
                    String jobTitle = c.getOrDefault("jobTitle", "N/A");
                    String total = c.getOrDefault("totalAmount", "N/A");
                    String commission = c.getOrDefault("commission", "N/A");
                    String tsRaw = c.getOrDefault("timestamp", "");

                    String dateStr = "";
                    if (!tsRaw.isEmpty()) {
                        try {
                            dateStr = sdf.format(new Date(Long.parseLong(tsRaw)));
                        } catch (Exception ignored) {
                        }
                    }

                    // ===== CARD =====
                    SFGBox card = new SFGBox(15, fc, bgc);
                    card.setBounds(10, yPos, 1510, 130);
                    card.setLayout(null);

                    // Row 1: job title
                    JLabel jobLbl = new JLabel("Job: " + jobTitle);
                    jobLbl.setBounds(20, 10, 900, 32);
                    jobLbl.setForeground(fc);
                    jobLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

                    // Row 1 right: date
                    JLabel dateLbl = new JLabel(dateStr);
                    dateLbl.setBounds(1100, 10, 390, 28);
                    dateLbl.setForeground(fc.darker());
                    dateLbl.setFont(new Font("Monospaced", Font.PLAIN, 14));

                    // Row 2: client → freelancer
                    JLabel partyLbl = new JLabel(
                            "Client: " + client + "    →    Freelancer: " + freelancer);
                    partyLbl.setBounds(20, 48, 900, 28);
                    partyLbl.setForeground(fc);
                    partyLbl.setFont(new Font("Monospaced", Font.PLAIN, 15));

                    // Row 3: amounts
                    JLabel amtLbl = new JLabel(String.format(
                            "Transaction: $%s     Commission (10%%): $%s", total, commission));
                    amtLbl.setBounds(20, 88, 1000, 28);
                    amtLbl.setForeground(fc);
                    amtLbl.setFont(new Font("Monospaced", Font.PLAIN, 15));

                    card.add(jobLbl);
                    card.add(dateLbl);
                    card.add(partyLbl);
                    card.add(amtLbl);
                    panel.add(card);

                    yPos += 150;
                }

                panel.setPreferredSize(new Dimension(1550, yPos + 20));
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error loading commission history: " + ex.getMessage());
        }

        // ===== SCROLL PANE =====
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBounds(25, 120, 1550, 700);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(bgc);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        add(backBtn);
        add(breadcrumb);
        add(title);
        add(scroll);

        setVisible(true);
    }
}
