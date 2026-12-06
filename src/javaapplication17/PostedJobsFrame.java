package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class PostedJobsFrame extends JFrame {

    public PostedJobsFrame(String clientUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Posted Jobs");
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

        // ===== BREADCRUMB =====
        JLabel breadcrumb = new JLabel("Dashboard  >  Posted Jobs");
        breadcrumb.setBounds(130, 15, 800, 30);
        breadcrumb.setForeground(fc);
        breadcrumb.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== TITLE =====
        JLabel title = new JLabel("Your Posted Jobs");
        title.setBounds(130, 50, 1400, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== JOBS PANEL =====
        JPanel jobsPanel = new JPanel();
        jobsPanel.setLayout(null);
        jobsPanel.setBackground(bgc);

        // ===== LOAD JOBS POSTED BY THIS CLIENT =====
        List<Map<String, String>> myJobs = new ArrayList<>();

        try {
            File file = new File("jobs.txt");
            if (file.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String trimmed = line.trim();
                        if (trimmed.isEmpty()) {
                            continue;
                        }
                        String[] parts = trimmed.split("\\|");
                        if (parts.length >= 6 && parts[0].trim().equals(clientUsername)) {
                            Map<String, String> job = new LinkedHashMap<>();
                            job.put("postedBy", parts[0].trim());
                            job.put("title", parts[1].trim());
                            job.put("description", parts[2].trim());
                            job.put("budget", parts[3].trim());
                            job.put("sector", parts[4].trim());
                            job.put("deadline", parts[5].trim());
                            myJobs.add(job);
                        }
                    }
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error loading jobs: " + ex.getMessage());
        }

        if (myJobs.isEmpty()) {
            JLabel noJobs = new JLabel("You haven't posted any jobs yet.");
            noJobs.setBounds(40, 10, 900, 40);
            noJobs.setForeground(fc);
            noJobs.setFont(new Font("Monospaced", Font.PLAIN, 20));
            jobsPanel.add(noJobs);
            jobsPanel.setPreferredSize(new Dimension(1550, 100));

        } else {
            int yPos = 10;

            for (Map<String, String> job : myJobs) {

                // Count proposals for this specific job
                int propCount = 0;
                try {
                    List<Map<String, String>> allProps
                            = ProposalManager.loadProposalsByClient(clientUsername);
                    for (Map<String, String> p : allProps) {
                        if (p.getOrDefault("jobTitle", "").equals(job.get("title"))) {
                            propCount++;
                        }
                    }
                } catch (IOException ignored) {
                }

                // ===== CARD (130px tall — same as JobListingsFrame) =====
                SFGBox card = new SFGBox(15, fc, bgc);
                card.setBounds(10, yPos, 1510, 130);
                card.setLayout(null);

                // Row 1: job title (y=10, h=35)
                JLabel jobTitle = new JLabel(job.getOrDefault("title", "N/A"));
                jobTitle.setBounds(20, 10, 900, 35);
                jobTitle.setForeground(fc);
                jobTitle.setFont(new Font("Monospaced", Font.BOLD, 20));

                // Row 2 left: budget  (y=50, h=28)
                JLabel jobBudget = new JLabel("Budget: $" + job.getOrDefault("budget", "N/A"));
                jobBudget.setBounds(20, 50, 400, 28);
                jobBudget.setForeground(fc);
                jobBudget.setFont(new Font("Monospaced", Font.PLAIN, 16));

                // Row 2 right: proposal count (same y)
                JLabel propCountLbl = new JLabel(propCount + " proposal(s)");
                propCountLbl.setBounds(500, 50, 300, 28);
                propCountLbl.setForeground(fc.darker());
                propCountLbl.setFont(new Font("Monospaced", Font.PLAIN, 16));

                // Row 3 left: deadline  (y=85, h=28)
                JLabel jobDeadline = new JLabel("Deadline: " + job.getOrDefault("deadline", "N/A"));
                jobDeadline.setBounds(20, 85, 400, 28);
                jobDeadline.setForeground(fc);
                jobDeadline.setFont(new Font("Monospaced", Font.PLAIN, 16));

                // Row 3 right: sector (same y)
                JLabel jobSector = new JLabel("Sector: " + job.getOrDefault("sector", "N/A"));
                jobSector.setBounds(500, 85, 700, 28);
                jobSector.setForeground(fc);
                jobSector.setFont(new Font("Monospaced", Font.PLAIN, 16));

                // View button — centred vertically in the card
                SFGButton viewBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "View");
                viewBtn.setBounds(1360, 45, 120, 40);
                viewBtn.btnText.setBounds(0, 0, 120, 40);

                final Map<String, String> jobFinal = job;
                viewBtn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        String sectorStr = jobFinal.getOrDefault("sector", "");
                        String parent = sectorStr;
                        String sub = sectorStr;
                        if (sectorStr.contains(" > ")) {
                            String[] sp = sectorStr.split(" > ", 2);
                            parent = sp[0].trim();
                            sub = sp[1].trim();
                        }
                        dispose();
                        new JobDetailsFrame(
                                clientUsername,
                                jobFinal,
                                sectorStr,
                                sub,
                                parent,
                                "client", // no Apply button shown
                                "posted" // back button returns here
                        );
                    }
                });

                card.add(jobTitle);
                card.add(jobBudget);
                card.add(propCountLbl);
                card.add(jobDeadline);
                card.add(jobSector);
                card.add(viewBtn);
                jobsPanel.add(card);

                yPos += 150;
            }

            jobsPanel.setPreferredSize(new Dimension(1550, yPos + 10));
        }

        // ===== SCROLL PANE =====
        JScrollPane scrollPane = new JScrollPane(jobsPanel);
        scrollPane.setBounds(25, 120, 1560, 680);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(bgc);
        scrollPane.setBackground(bgc);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(breadcrumb);
        add(title);
        add(backBtn);
        add(scrollPane);

        setVisible(true);
    }
}
