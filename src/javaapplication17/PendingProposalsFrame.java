package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class PendingProposalsFrame extends JFrame {

    public PendingProposalsFrame(String clientUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Pending Proposals");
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
                new ClientDashboardFrame(clientUsername);
            }
        });

        // ===== TITLE =====
        JLabel title = new JLabel("Pending Proposals");
        title.setBounds(130, 50, 1000, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== PENDING PROPOSAL NAVIGATOR LABEL =====
        JLabel PPNavigator = new JLabel("Dashboard  >  Pending Proposals");
        PPNavigator.setBounds(130, 15, 800, 30);
        PPNavigator.setForeground(fc);
        PPNavigator.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== PROPOSALS PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        try {
            List<Map<String, String>> proposals
                    = ProposalManager.loadProposalsByClient(clientUsername);

            if (proposals.isEmpty()) {
                JLabel noProps = new JLabel("No proposals received yet.");
                noProps.setBounds(40, 10, 900, 40);
                noProps.setForeground(fc);
                noProps.setFont(new Font("Monospaced", Font.PLAIN, 20));
                panel.add(noProps);
                panel.setPreferredSize(new Dimension(1550, 100));

            } else {

                // Group proposals by jobTitle — pending only
                Map<String, List<Map<String, String>>> byJob = new LinkedHashMap<>();
                for (Map<String, String> p : proposals) {
                    if ("accepted".equals(p.get("status"))) continue; // hide accepted
                    String jt = p.getOrDefault("jobTitle", "Unknown Job");
                    byJob.computeIfAbsent(jt, k -> new ArrayList<>()).add(p);
                }

                if (byJob.isEmpty()) {
                    JLabel noProps = new JLabel("No pending proposals.");
                    noProps.setBounds(40, 10, 900, 40);
                    noProps.setForeground(fc);
                    noProps.setFont(new Font("Monospaced", Font.PLAIN, 20));
                    panel.add(noProps);
                    panel.setPreferredSize(new Dimension(1550, 100));
                } else {
                int yPos = 10;

                for (Map.Entry<String, List<Map<String, String>>> entry : byJob.entrySet()) {
                    String jobTitle = entry.getKey();
                    List<Map<String, String>> jobProps = entry.getValue();

                    // ===== JOB GROUP HEADER CARD =====
                    SFGBox jobHeader = new SFGBox(15, fc, bgc);
                    jobHeader.setBounds(10, yPos, 1510, 50);
                    jobHeader.setLayout(null);

                    JLabel jobTitleLbl = new JLabel(jobTitle);
                    jobTitleLbl.setBounds(20, 10, 900, 30);
                    jobTitleLbl.setForeground(fc);
                    jobTitleLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

                    JLabel countLbl = new JLabel(jobProps.size() + " proposal(s)");
                    countLbl.setBounds(950, 10, 300, 30);
                    countLbl.setForeground(fc.darker());
                    countLbl.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    jobHeader.add(jobTitleLbl);
                    jobHeader.add(countLbl);
                    panel.add(jobHeader);
                    yPos += 65;

                    // ===== INDIVIDUAL PROPOSAL CARDS =====
                    for (Map<String, String> prop : jobProps) {
                        String freelancer = prop.getOrDefault("freelancer", "N/A");
                        String snippet = prop.getOrDefault("proposal", "");
                        if (snippet.length() > 120) {
                            snippet = snippet.substring(0, 120) + "...";
                        }

                        SFGBox card = new SFGBox(15, fc, bgc);
                        card.setBounds(30, yPos, 1490, 120);
                        card.setLayout(null);

                        JLabel flName = new JLabel("Applicant: " + freelancer);
                        flName.setBounds(20, 10, 600, 30);
                        flName.setForeground(fc);
                        flName.setFont(new Font("Monospaced", Font.BOLD, 17));

                        JLabel snippetLbl = new JLabel("<html>" + snippet + "</html>");
                        snippetLbl.setBounds(20, 48, 1200, 55);
                        snippetLbl.setForeground(fc);
                        snippetLbl.setFont(new Font("Monospaced", Font.PLAIN, 14));

                        SFGButton viewBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "View");
                        viewBtn.setBounds(1340, 38, 120, 40);
                        viewBtn.btnText.setBounds(0, 0, 120, 40);

                        final Map<String, String> propFinal = prop;
                        final List<Map<String, String>> jobPropsFinal = jobProps;

                        viewBtn.addMouseListener(new MouseAdapter() {
                            @Override
                            public void mouseClicked(MouseEvent e) {
                                dispose();
                                new ProposalsDetailsFrame(
                                        clientUsername,
                                        propFinal,
                                        jobPropsFinal
                                );
                            }
                        });

                        card.add(flName);
                        card.add(snippetLbl);
                        card.add(viewBtn);
                        panel.add(card);
                        yPos += 140;
                    }

                    yPos += 20; // spacing between job groups
                }

                panel.setPreferredSize(new Dimension(1550, yPos + 20));
                } // end else (byJob not empty)
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error loading proposals: " + ex.getMessage());
        }

        // ===== SCROLL PANE =====
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setBounds(25, 120, 1560, 680);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(bgc);
        scrollPane.setBackground(bgc);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(PPNavigator);
        add(title);
        add(backBtn);
        add(scrollPane);

        setVisible(true);
    }
}
