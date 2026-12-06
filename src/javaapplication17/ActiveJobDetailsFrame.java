package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import javax.swing.*;

public class ActiveJobDetailsFrame extends JFrame {

    public ActiveJobDetailsFrame(String username, String role,
            Map<String, String> job, String clientUsername, String freelancerUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Active Job Details");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String jobTitle = job.getOrDefault("title", "N/A");

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "<");
        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);
        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new ActiveJobsFrame(username, role);
            }
        });

        // ===== JOB TITLE =====
        JLabel titleLbl = new JLabel(jobTitle);
        titleLbl.setBounds(40, 50, 1400, 60);
        titleLbl.setForeground(fc);
        titleLbl.setFont(new Font("Monospaced", Font.BOLD, 32));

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
        descArea.setBounds(40, 205, 1500, 160);
        descArea.setForeground(fc);
        descArea.setBackground(bgc);
        descArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setEditable(false);
        descArea.setOpaque(false);

        // ===== BUDGET =====
        JLabel budget = new JLabel("Budget: $" + job.getOrDefault("budget", "N/A"));
        budget.setBounds(40, 380, 500, 35);
        budget.setForeground(fc);
        budget.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== DEADLINE =====
        JLabel deadline = new JLabel("Deadline: " + job.getOrDefault("deadline", "N/A"));
        deadline.setBounds(40, 425, 500, 35);
        deadline.setForeground(fc);
        deadline.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== COUNTERPART LABEL =====
        JLabel counterpartLbl = new JLabel(
                role.equals("client")
                ? "Freelancer: " + freelancerUsername
                : "Client: " + clientUsername);
        counterpartLbl.setBounds(40, 470, 700, 35);
        counterpartLbl.setForeground(fc);
        counterpartLbl.setFont(new Font("Monospaced", Font.PLAIN, 18));

        add(titleLbl);
        add(sector);
        add(descLabel);
        add(descArea);
        add(budget);
        add(deadline);
        add(counterpartLbl);
        add(backBtn);

        // ===== PAYMENT SECTION — client only =====
        if ("client".equals(role)) {

            // ── separator label ──
            JLabel paySection = new JLabel("── Payment ──────────────────────────────");
            paySection.setBounds(40, 530, 900, 30);
            paySection.setForeground(fc.darker());
            paySection.setFont(new Font("Monospaced", Font.PLAIN, 16));

            // ── live balance label ──
            final double[] bal = {0};
            try {
                bal[0] = BalanceManager.getBalance(clientUsername);
            } catch (Exception ignored) {
            }

            JLabel balanceLbl = new JLabel(String.format("Your Balance:  $%.2f", bal[0]));
            balanceLbl.setBounds(40, 570, 500, 35);
            balanceLbl.setForeground(fc);
            balanceLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

            // ── amount field label ──
            JLabel amtLabel = new JLabel("Amount (USD):");
            amtLabel.setBounds(40, 625, 220, 35);
            amtLabel.setForeground(fc);
            amtLabel.setFont(new Font("Monospaced", Font.PLAIN, 18));

            // ── amount field ──
            SFGTextField amountField = new SFGTextField(15, "  Enter amount");
            amountField.setBounds(270, 625, 280, 40);
            amountField.setBackground(bgc);
            amountField.setForeground(fc);

            // ── pay button ──
            SFGButton payBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Pay Freelancer");
            payBtn.setBounds(40, 690, 320, 60);
            payBtn.btnText.setBounds(0, 0, 320, 60);

            payBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    String txt = amountField.getText().trim();

                    if (txt.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please enter a payment amount.");
                        return;
                    }

                    double amount;
                    try {
                        amount = Double.parseDouble(txt);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                        return;
                    }

                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(null, "Amount must be greater than $0.");
                        return;
                    }

                    // ── check balance ──
                    try {
                        double currentBal = BalanceManager.getBalance(clientUsername);
                        if (currentBal < amount) {
                            int choice = JOptionPane.showConfirmDialog(null,
                                    String.format(
                                            "Insufficient balance.\n"
                                            + "Your balance: $%.2f\n"
                                            + "Required:     $%.2f\n\n"
                                            + "Would you like to deposit funds now?",
                                            currentBal, amount),
                                    "Insufficient Balance",
                                    JOptionPane.YES_NO_OPTION);

                            if (choice == JOptionPane.YES_OPTION) {
                                // Go back to dashboard so user can deposit
                                dispose();
                                new ClientDashboardFrame(clientUsername);
                            }
                            return;
                        }

                        // ── transfer ──
                        BalanceManager.transfer(clientUsername, freelancerUsername, amount, jobTitle);

                        // ── update balance label ──
                        bal[0] -= amount;
                        balanceLbl.setText(String.format("Your Balance:  $%.2f", bal[0]));

                        JOptionPane.showMessageDialog(null,
                                String.format("$%.2f paid to %s successfully!", amount, freelancerUsername));

                        dispose();
                        new LeaveRatingFrame(clientUsername, freelancerUsername, jobTitle);

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Payment error: " + ex.getMessage());
                    }
                }
            });

            add(paySection);
            add(balanceLbl);
            add(amtLabel);
            add(amountField);
            add(payBtn);
        }

        setVisible(true);
    }
}
