package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class ActiveJobsFrame extends JFrame {

    public ActiveJobsFrame(String username, String role) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Active Jobs");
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

        // ===== BREADCRUMB =====
        JLabel breadcrumb = new JLabel("Dashboard  >  Active Jobs");
        breadcrumb.setBounds(130, 15, 800, 30);
        breadcrumb.setForeground(fc);
        breadcrumb.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== TITLE =====
        JLabel title = new JLabel("Active Jobs");
        title.setBounds(130, 50, 800, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 32));

        // ===== PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(bgc);

        try {
            // Load accepted proposals for this user
            List<Map<String, String>> proposals;
            if (role.equals("client")) {
                proposals = ProposalManager.loadProposalsByClient(username);
            } else {
                proposals = ProposalManager.loadProposalsByFreelancer(username);
            }

            List<Map<String, String>> active = new ArrayList<>();
            for (Map<String, String> p : proposals) {
                if ("accepted".equals(p.get("status"))) {
                    active.add(p);
                }
            }

            if (active.isEmpty()) {
                JLabel none = new JLabel("No active jobs.");
                none.setBounds(40, 20, 600, 40);
                none.setForeground(fc);
                none.setFont(new Font("Monospaced", Font.PLAIN, 20));
                panel.add(none);
                panel.setPreferredSize(new Dimension(1550, 100));

            } else {
                int yPos = 10;

                for (Map<String, String> p : active) {
                    String jobTitle = p.getOrDefault("jobTitle", "N/A");
                    String client = p.getOrDefault("client", "N/A");
                    String freelancer = p.getOrDefault("freelancer", "N/A");

                    SFGBox card = new SFGBox(15, fc, bgc);
                    card.setBounds(10, yPos, 1510, 110);
                    card.setLayout(null);

                    JLabel titleLbl = new JLabel("Job: " + jobTitle);
                    titleLbl.setBounds(20, 10, 900, 32);
                    titleLbl.setForeground(fc);
                    titleLbl.setFont(new Font("Monospaced", Font.BOLD, 20));

                    String counterpartLabel = role.equals("client")
                            ? "Freelancer: " + freelancer
                            : "Client: " + client;

                    JLabel counterpart = new JLabel(counterpartLabel);
                    counterpart.setBounds(20, 50, 700, 28);
                    counterpart.setForeground(fc);
                    counterpart.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    // View button — loads full job details with Payment button
                    SFGButton viewBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "View");
                    viewBtn.setBounds(1360, 35, 120, 40);
                    viewBtn.btnText.setBounds(0, 0, 120, 40);

                    final String jt = jobTitle;
                    final String cl = client;
                    final String fl = freelancer;

                    viewBtn.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            // Load the full job map from jobs.txt
                            Map<String, String> jobMap = JobManager.findJob(jt, cl);
                            if (jobMap == null) {
                                JOptionPane.showMessageDialog(null, "Job details not found.");
                                return;
                            }
                            dispose();
                            new ActiveJobDetailsFrame(username, role, jobMap, cl, fl);
                        }
                    });

                    card.add(titleLbl);
                    card.add(counterpart);
                    card.add(viewBtn);
                    panel.add(card);

                    yPos += 130;
                }

                panel.setPreferredSize(new Dimension(1550, yPos + 20));
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error loading active jobs: " + ex.getMessage());
        }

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
