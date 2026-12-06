package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.swing.*;

public class ProposalsDetailsFrame extends JFrame {

    public ProposalsDetailsFrame(String clientUsername,
            Map<String, String> proposal,
            List<Map<String, String>> allProposalsForJob) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        String freelancer = proposal.getOrDefault("freelancer", "N/A");
        String jobTitle = proposal.getOrDefault("jobTitle", "N/A");
        String propText = proposal.getOrDefault("proposal", "N/A");

        setTitle("Proposal — " + freelancer);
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
                new PendingProposalsFrame(clientUsername);
            }
        });

        // ===== JOB TITLE =====
        JLabel jobLbl = new JLabel("Job: " + jobTitle);
        jobLbl.setBounds(40, 50, 1400, 55);
        jobLbl.setForeground(fc);
        jobLbl.setFont(new Font("Monospaced", Font.BOLD, 28));

        // ===== FREELANCER NAME =====
        JLabel flLbl = new JLabel("Applicant: " + freelancer);
        flLbl.setBounds(40, 115, 800, 35);
        flLbl.setForeground(fc);
        flLbl.setFont(new Font("Monospaced", Font.PLAIN, 20));

        // ===== PROPOSAL LABEL =====
        JLabel propLabel = new JLabel("Proposal:");
        propLabel.setBounds(40, 165, 400, 35);
        propLabel.setForeground(fc);
        propLabel.setFont(new Font("Monospaced", Font.BOLD, 18));

        // ===== PROPOSAL TEXT AREA =====
        JTextArea propArea = new JTextArea(propText);
        propArea.setBounds(40, 210, 1500, 380);
        propArea.setForeground(fc);
        propArea.setBackground(bgc);
        propArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        propArea.setLineWrap(true);
        propArea.setWrapStyleWord(true);
        propArea.setEditable(false);
        propArea.setOpaque(false);

        // ===== PROPOSAL BOX =====
        SFGBox propBox = new SFGBox(15, fc, bgc);
        propBox.setBounds(25, 195, 1535, 415);

        // ===== ACCEPT BUTTON =====
        SFGButton acceptBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Accept Proposal");
        acceptBtn.setBounds(40, 650, 350, 60);
        acceptBtn.btnText.setBounds(0, 0, 350, 60);
        acceptBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Accept " + freelancer + "'s proposal for \"" + jobTitle + "\"?",
                        "Confirm Selection",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        ProposalManager.updateProposalStatus(
                                freelancer, jobTitle, clientUsername, "accepted");

                        // Reject every other pending proposal for this job
                        for (Map<String, String> other : allProposalsForJob) {
                            String otherFl = other.getOrDefault("freelancer", "");
                            if (!otherFl.equals(freelancer)) {
                                ProposalManager.updateProposalStatus(
                                        otherFl, jobTitle, clientUsername, "rejected");
                            }
                        }

                        JOptionPane.showMessageDialog(null, "Proposal accepted successfully!");
                        dispose();
                        new PendingProposalsFrame(clientUsername);

                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null, "Error updating proposal!");
                        dispose();
                        new PendingProposalsFrame(clientUsername);
                    }
                }
            }
        });

        // ===== OTHER PROPOSALS COUNT =====
        int othersCount = allProposalsForJob.size() - 1;
        if (othersCount > 0) {
            JLabel othersLbl = new JLabel(othersCount + " other proposal(s) submitted for this job.");
            othersLbl.setBounds(420, 660, 700, 40);
            othersLbl.setForeground(fc.darker());
            othersLbl.setFont(new Font("Monospaced", Font.PLAIN, 16));
            add(othersLbl);
        }

        add(backBtn);
        add(jobLbl);
        add(flLbl);
        add(propLabel);
        add(propArea);
        add(propBox);
        add(acceptBtn);

        setVisible(true);
    }
}
