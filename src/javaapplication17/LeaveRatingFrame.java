package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;

public class LeaveRatingFrame extends JFrame {

    public LeaveRatingFrame(String clientUsername, String freelancerUsername, String jobTitle) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Leave a Rating");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel title = new JLabel("Rate your experience with " + freelancerUsername);
        title.setBounds(200, 60, 1200, 55);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== JOB LABEL =====
        JLabel jobLbl = new JLabel("Job: " + jobTitle);
        jobLbl.setBounds(200, 125, 1000, 35);
        jobLbl.setForeground(fc);
        jobLbl.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== STAR RATING DROPDOWN =====
        JLabel starLabel = new JLabel("Star Rating:");
        starLabel.setBounds(200, 200, 250, 40);
        starLabel.setForeground(fc);
        starLabel.setFont(new Font("Monospaced", Font.BOLD, 20));

        Map<String, String[]> starCategories = new LinkedHashMap<>(); // namecheap.com
        starCategories.put("Rating", new String[]{
            "★★★★★  5 - Excellent",
            "★★★★☆  4 - Very Good",
            "★★★☆☆  3 - Good",
            "★★☆☆☆  2 - Fair",
            "★☆☆☆☆  1 - Poor"
        });

        SFGDropdownBar starDropdown = new SFGDropdownBar(starCategories, 15);
        starDropdown.setBounds(450, 200, 280, 40);

        // ===== REVIEW LABEL =====
        JLabel reviewLabel = new JLabel("Review:");
        reviewLabel.setBounds(200, 280, 200, 40);
        reviewLabel.setForeground(fc);
        reviewLabel.setFont(new Font("Monospaced", Font.BOLD, 20));

        // ===== REVIEW TEXT FIELD =====
        SFGTFNonCentered reviewField = new SFGTFNonCentered(15, "  Write your review here...");
        reviewField.setBounds(200, 330, 1200, 350);
        reviewField.setBackground(bgc);
        reviewField.setForeground(fc);

        // ===== SUBMIT BUTTON =====
        SFGButton submitBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Submit Rating");
        submitBtn.setBounds(200, 720, 300, 60);
        submitBtn.btnText.setBounds(0, 0, 300, 60);

        submitBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String selected = starDropdown.getSelectedValue();
                String reviewText = reviewField.getText().trim();

                // Parse stars from the selected string (first character is the count digit)
                int stars = 5;
                try {
                    // selected value looks like "Rating > ★★★★★  5 - Excellent"
                    String val = selected;
                    if (val.contains(">")) {
                        val = val.substring(val.lastIndexOf(">") + 1).trim();
                    }
                    // find the digit
                    for (char c : val.toCharArray()) {
                        if (Character.isDigit(c)) {
                            stars = Character.getNumericValue(c);
                            break;
                        }
                    }
                } catch (Exception ignored) {
                }

                if (reviewText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please write a review before submitting!");
                    return;
                }

                try {
                    if (RatingManager.alreadyRated(freelancerUsername, clientUsername, jobTitle)) {
                        JOptionPane.showMessageDialog(null, "You have already rated this freelancer for this job.");
                        dispose();
                        new ClientDashboardFrame(clientUsername);
                        return;
                    }

                    RatingManager.saveRating(freelancerUsername, clientUsername, jobTitle, stars, reviewText);
                    JOptionPane.showMessageDialog(null, "Rating submitted! Thank you.");
                    dispose();
                    new ClientDashboardFrame(clientUsername);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error saving rating: " + ex.getMessage());
                }
            }
        });

        // ===== SKIP BUTTON =====
        SFGButton skipBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Skip");
        skipBtn.setBounds(530, 720, 150, 60);
        skipBtn.btnText.setBounds(0, 0, 150, 60);
        skipBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new ClientDashboardFrame(clientUsername);
            }
        });

        add(title);
        add(jobLbl);
        add(starLabel);
        add(starDropdown);
        add(reviewLabel);
        add(reviewField);
        add(submitBtn);
        add(skipBtn);

        setVisible(true);
    }
}
