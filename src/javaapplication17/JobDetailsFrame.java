package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import javax.swing.*;

public class JobDetailsFrame extends JFrame {

    // origin = "listings" → back goes to JobListingsFrame
    // origin = "posted"   → back goes 
    public JobDetailsFrame(String username, Map<String, String> job,
            String fullSector, String subCategory,
            String parentCategory, String role, String origin) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Job Details");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Back");
        backBtn.setBounds(40, 770, 150, 40);
        backBtn.btnText.setBounds(0, 0, 150, 40);
        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                if ("posted".equals(origin)) {
                    // came from Posted Jobs — go back there
                    new PostedJobsFrame(username);
                } else {
                    // came from Job Listings — go back there
                    new JobListingsFrame(username, fullSector, subCategory, parentCategory, role);
                }
            }
        });

        // ===== JOB TITLE =====
        JLabel jobTitle = new JLabel(job.getOrDefault("title", "N/A"));
        jobTitle.setBounds(40, 50, 1400, 60);
        jobTitle.setForeground(fc);
        jobTitle.setFont(new Font("Monospaced", Font.BOLD, 32));

        // ===== SECTOR =====
        JLabel sector = new JLabel("Sector: " + job.getOrDefault("sector", "N/A"));
        sector.setBounds(40, 120, 800, 35);
        sector.setForeground(fc);
        sector.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== DESCRIPTION LABEL =====
        JLabel descLabel = new JLabel("Description:");
        descLabel.setBounds(40, 165, 400, 35);
        descLabel.setForeground(fc);
        descLabel.setFont(new Font("Monospaced", Font.BOLD, 18));

        // ===== DESCRIPTION AREA =====
        JTextArea descArea = new JTextArea(job.getOrDefault("description", "N/A"));
        descArea.setBounds(40, 205, 1500, 200);
        descArea.setForeground(fc);
        descArea.setBackground(bgc);
        descArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setEditable(false);
        descArea.setOpaque(false);

        // ===== BUDGET =====
        JLabel budget = new JLabel("Budget: $" + job.getOrDefault("budget", "N/A"));
        budget.setBounds(40, 420, 600, 35);
        budget.setForeground(fc);
        budget.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== DEADLINE =====
        JLabel deadline = new JLabel("Deadline: " + job.getOrDefault("deadline", "N/A"));
        deadline.setBounds(40, 465, 600, 35);
        deadline.setForeground(fc);
        deadline.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== POSTED BY =====
        JLabel postedBy = new JLabel("Posted by: " + job.getOrDefault("postedBy", "N/A"));
        postedBy.setBounds(40, 510, 600, 35);
        postedBy.setForeground(fc);
        postedBy.setFont(new Font("Monospaced", Font.PLAIN, 18));

        add(jobTitle);
        add(sector);
        add(descLabel);
        add(descArea);
        add(budget);
        add(deadline);
        add(postedBy);
        add(backBtn);

        // ===== APPLY BUTTON — only for freelancers =====
        if ("freelancer".equals(role)) {
            SFGButton applyBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Apply for Job");
            applyBtn.setBounds(40, 600, 300, 50);
            applyBtn.btnText.setBounds(0, 0, 300, 50);
            applyBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    String clientUsername = job.getOrDefault("postedBy", "");
                    String jobTitleStr = job.getOrDefault("title", "");
                    dispose();
                    new ApplyJobDesc(
                            username,
                            jobTitleStr,
                            clientUsername,
                            job,
                            fullSector,
                            subCategory,
                            parentCategory
                    );
                }
            });
            add(applyBtn);
        }

        setVisible(true);
    }
}
