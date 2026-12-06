package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Date;
import javax.swing.*;

public class PostJobFormFrame extends JFrame {

    private JFrame previousFrame;
    private String username;

    public PostJobFormFrame(JFrame previousFrame, String username) {
        this.previousFrame = previousFrame;
        this.username = username;
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Post a Job");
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
            public void mousePressed(MouseEvent e) {
                dispose();
                previousFrame.setVisible(true);
            }
        });

        // ===== JOB TITLE LABEL =====
        JLabel jobTitleLabel = new JLabel("Job Title: ");
        jobTitleLabel.setBounds(35, 84, 165, 60);
        jobTitleLabel.setForeground(fc);
        jobTitleLabel.setOpaque(false);
        jobTitleLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== JOB TITLE FIELD =====
        SFGTextField tf1 = new SFGTextField(15, "  Title");
        tf1.setBackground(bgc);
        tf1.setForeground(fc);
        tf1.setBounds(400, 90, 1100, 50);

        // ===== JOB DESCRIPTION LABEL =====
        JLabel jobDescLabel = new JLabel("Job Description: ");
        jobDescLabel.setBounds(35, 175, 255, 60);
        jobDescLabel.setForeground(fc);
        jobDescLabel.setOpaque(false);
        jobDescLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== JOB DESCRIPTION FIELD =====
        SFGTFNonCentered tf2 = new SFGTFNonCentered(15, "  Type Job Description");
        tf2.setBackground(bgc);
        tf2.setForeground(fc);
        tf2.setBounds(400, 190, 1100, 200);

        // ===== JOB BUDGET LABEL =====
        JLabel jobBudgetLabel = new JLabel("Job Budget: ");
        jobBudgetLabel.setBounds(35, 433, 180, 60);
        jobBudgetLabel.setForeground(fc);
        jobBudgetLabel.setOpaque(false);
        jobBudgetLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== JOB BUDGET FIELD =====
        SFGTextField tf3 = new SFGTextField(15, "  Budget Amount (In USD)");
        tf3.setBackground(bgc);
        tf3.setForeground(fc);
        tf3.setBounds(400, 440, 1100, 50);

        // ===== CATEGORY DATA =====
        Map<String, String[]> categories = new LinkedHashMap<>();
        categories.put("Web Development", new String[]{"Frontend Development", "Backend Development", "Full Stack Development", "Wordpress Development", "E-commerce Development"});
        categories.put("Mobile App Development", new String[]{"Android Development", "iOS Development", "Flutter Development", "React Native Development", "Mobile UI/UX Design"});
        categories.put("Graphic Design", new String[]{"Logo Design", "Brand Identity Design", "Social Media Design", "Packaging Design", "Print Design"});
        categories.put("Writing & Translation", new String[]{"Copywriting", "Content Writing", "Technical Writing", "Translation", "Proofreading & Editing"});
        categories.put("Digital Marketing", new String[]{"SEO", "Social Media Marketing", "Email Marketing", "PPC Advertising", "Affiliate Marketing"});
        categories.put("Video & Animation", new String[]{"Video Editing", "Motion Graphics", "2D Animation", "3D Animation", "VFX"});
        categories.put("Business & Finance", new String[]{"Accounting", "Financial Analysis", "Business Consulting", "Virtual Assistance", "Project Management"});
        categories.put("Cybersecurity & IT", new String[]{"Network Security", "Ethical Hacking", "Cloud Computing", "System Administration", "Technical Support"});

        // ===== DROPDOWN =====
        SFGDropdownBar dropdown = new SFGDropdownBar(categories, 15);
        dropdown.setBounds(400, 520, 250, 35);

        // ===== SECTOR LABEL =====
        JLabel sectorLabel = new JLabel("Sector: ");
        sectorLabel.setBounds(35, 510, 130, 50);
        sectorLabel.setForeground(fc);
        sectorLabel.setOpaque(false);
        sectorLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== DEADLINE LABEL =====
        JLabel deadlineDateLabel = new JLabel("Deadline Date: ");
        deadlineDateLabel.setBounds(35, 582, 225, 50);
        deadlineDateLabel.setForeground(fc);
        deadlineDateLabel.setOpaque(false);
        deadlineDateLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== DATE FIELDS =====
        SFGTextField day = new SFGTextField(15, "  DD");
        day.setBackground(bgc);
        day.setForeground(fc);
        day.setBounds(400, 585, 50, 50);

        SFGTextField month = new SFGTextField(15, "  MM");
        month.setBackground(bgc);
        month.setForeground(fc);
        month.setBounds(475, 585, 50, 50);

        SFGTextField year = new SFGTextField(15, "  YY");
        year.setBackground(bgc);
        year.setForeground(fc);
        year.setBounds(550, 585, 50, 50);

        // ===== POST JOB BUTTON =====
        SFGButton postBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Post Job");
        postBtn.setBounds(35, 740, 1466, 60);
        postBtn.btnText.setBounds(0, 0, 1550, 60);
        postBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                SwingUtilities.invokeLater(() -> {
                    try {
                        String title = tf1.getText().trim();
                        String description = tf2.getText().trim();
                        String budget = tf3.getText().trim();
                        
                        String sector = dropdown.getSelectedValue();
                        
                        System.out.println("Sector being saved: [" + sector + "]");

                        int getDay = Integer.parseInt(day.getText().trim());
                        int getMonth = Integer.parseInt(month.getText().trim());
                        int getYear = Integer.parseInt(year.getText().trim());

                        String trueDay = "";
                        String trueMonth = "";
                        String trueYear = "";

                        if (title.isEmpty() || description.isEmpty() || budget.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Please fill in all fields!");
                            return;
                        }

                        if (getDay >= 1 && getDay <= 31) {
                            trueDay = getDay + "";
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid day!");
                            return;
                        }

                        if (getMonth >= 1 && getMonth <= 12) {
                            trueMonth = getMonth + "";
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid month!");
                            return;
                        }

                        int temp = getYear;
                        int count = 0;
                        while (temp != 0) {
                            temp /= 10;
                            count++;
                        }
                        if (count == 4) {
                            trueYear = getYear + "";
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid year!");
                            return;
                        }
                        
                        JobManager.saveJob(
                                title,
                                description,
                                budget,
                                sector,
                                trueDay,
                                trueMonth,
                                trueYear,
                                username
                        );
                        
                        File file = new File("clients", username + ".txt");
                        String clientDesc = "";
                        int activeJobs = 0;
                        int totalJobs = 0;

                        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                            String line;
                            String prevLine = null;
                            while ((line = br.readLine()) != null) {
                                if (line.equals(prevLine)) {
                                    break;
                                }
                                prevLine = line;
                                String[] parts = line.split(",");
                                if (parts.length >= 4) {
                                    clientDesc = parts[1];
                                    activeJobs = Integer.parseInt(parts[2]);
                                    totalJobs = Integer.parseInt(parts[3]);
                                }
                            }
                        }

                        activeJobs++;
                        totalJobs++;
                        ClientProfileManager.saveAccount(username, clientDesc, activeJobs, totalJobs);

                        JOptionPane.showMessageDialog(null, "Job posted successfully!");
                        dispose();
                        new ClientDashboardFrame(username);

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Date fields must contain numbers only!");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error saving job: " + ex.getMessage());
                    }
                });
            }
        });

        // ===== ADDING EVERYTHING =====
        add(backBtn);
        add(jobTitleLabel);
        add(jobDescLabel);
        add(jobBudgetLabel);
        add(sectorLabel);
        add(deadlineDateLabel);
        add(tf1);
        add(tf2);
        add(tf3);
        add(dropdown);
        add(day);
        add(month);
        add(year);
        add(postBtn);

        setVisible(true);
    }
}
