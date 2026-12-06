package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.Map;
import javax.swing.*;

public class JobListingsFrame extends JFrame {

    public JobListingsFrame(String username, String fullSector,
            String subCategory, String parentCategory, String role) {
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Jobs - " + subCategory);
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== BRANCH DIRECTED LABEL =====
        JLabel redirect = new JLabel(parentCategory + "  >  " + subCategory);
        redirect.setBounds(130, 15, 1000, 35);
        redirect.setForeground(fc);
        redirect.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== TITLE =====
        JLabel title = new JLabel("Available Jobs: " + subCategory);
        title.setBounds(130, 50, 1400, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "<");
        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);
        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                if (role.equals("freelancer")) {
                    new FreelancerDashboardFrame(username);
                } else {
                    new ClientDashboardFrame(username);
                }
            }
        });

        // ===== JOBS PANEL =====
        JPanel jobsPanel = new JPanel();
        jobsPanel.setLayout(null);
        jobsPanel.setBackground(bgc);

        // ===== LOAD JOBS =====
        try {
            List<Map<String, String>> jobs = JobManager.loadJobsBySector(fullSector);

            if (jobs.isEmpty()) {
                JLabel noJobs = new JLabel("No jobs posted in this category yet.");
                noJobs.setBounds(40, 10, 900, 40);
                noJobs.setForeground(fc);
                noJobs.setFont(new Font("Monospaced", Font.PLAIN, 20));
                jobsPanel.add(noJobs);
                jobsPanel.setPreferredSize(new Dimension(1550, 100));

            } else {
                int yPos = 10;
                for (Map<String, String> job : jobs) {

                    SFGBox jobCard = new SFGBox(15, fc, bgc);
                    jobCard.setBounds(10, yPos, 1510, 130);
                    jobCard.setLayout(null);

                    JLabel jobTitle = new JLabel(job.getOrDefault("title", "N/A"));
                    jobTitle.setBounds(20, 10, 900, 35);
                    jobTitle.setForeground(fc);
                    jobTitle.setFont(new Font("Monospaced", Font.BOLD, 20));

                    JLabel jobBudget = new JLabel("Budget: $" + job.getOrDefault("budget", "N/A"));
                    jobBudget.setBounds(20, 50, 400, 30);
                    jobBudget.setForeground(fc);
                    jobBudget.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    JLabel jobDeadline = new JLabel("Deadline: " + job.getOrDefault("deadline", "N/A"));
                    jobDeadline.setBounds(20, 85, 400, 30);
                    jobDeadline.setForeground(fc);
                    jobDeadline.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    JLabel jobPostedBy = new JLabel("Posted by: " + job.getOrDefault("postedBy", "N/A"));
                    jobPostedBy.setBounds(500, 50, 400, 30);
                    jobPostedBy.setForeground(fc);
                    jobPostedBy.setFont(new Font("Monospaced", Font.PLAIN, 16));

                    SFGButton viewBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "View");
                    viewBtn.setBounds(1360, 45, 120, 40);
                    viewBtn.btnText.setBounds(0, 0, 120, 40);
                    viewBtn.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            dispose();
                            new JobDetailsFrame(username, job, fullSector, subCategory, parentCategory, role, "listings");
                        }
                    });

                    jobCard.add(jobTitle);
                    jobCard.add(jobBudget);
                    jobCard.add(jobDeadline);
                    jobCard.add(jobPostedBy);
                    jobCard.add(viewBtn);
                    jobsPanel.add(jobCard); // ← add to panel not frame

                    yPos += 150;
                }

                // ← set panel height based on number of jobs
                jobsPanel.setPreferredSize(new Dimension(1550, yPos + 10));
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error loading jobs: " + ex.getMessage());
        }

        // ===== SCROLL PANE WRAPPED JOBS PANEL =====
        JScrollPane scrollPane = new JScrollPane(jobsPanel);
        scrollPane.setBounds(25, 120, 1560, 680);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(bgc);
        scrollPane.setBackground(bgc);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(redirect);
        add(title);
        add(backBtn);
        add(scrollPane);

        setVisible(true);
    }
}
