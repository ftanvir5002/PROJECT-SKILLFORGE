package javaapplication17;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class ApplyJobDesc extends JFrame {

    public ApplyJobDesc(String freelancerUsername, String jobTitle,
            String clientUsername,
            java.util.Map<String, String> job,
            String fullSector, String subCategory,
            String parentCategory) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Add your proposal");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel title = new JLabel("Proposal description");
        title.setBounds(600, 30, 600, 60);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 36));

        // ===== JOB CONTEXT LABEL =====
        JLabel jobLabel = new JLabel("Applying for: " + jobTitle);
        jobLabel.setBounds(35, 90, 1200, 30);
        jobLabel.setForeground(fc);
        jobLabel.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== PROPOSAL TEXT FIELD =====
        SFGTFNonCentered fLPDesc = new SFGTFNonCentered(15, "  Write your proposal here...");
        fLPDesc.setBounds(35, 140, 1530, 530);
        fLPDesc.setBackground(bgc);
        fLPDesc.setForeground(fc);

        // ===== BACK BUTTON =====
        SFGButton backBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "<");
        backBtn.setBounds(10, 10, 30, 30);
        backBtn.btnText.setBounds(0, -1, 30, 30);
        backBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new JobDetailsFrame(
                        freelancerUsername,
                        job,
                        fullSector,
                        subCategory,
                        parentCategory,
                        "freelancer",
                        "listings"
                );
            }
        });

        // ===== SUBMIT BUTTON =====
        SFGButton submitBtn = new SFGButton(10, fc, bgc, fc, fc.darker(), "Submit Proposal");
        submitBtn.setBounds(35, 710, 300, 50);
        submitBtn.btnText.setBounds(0, 0, 300, 50);

        submitBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String proposalText = fLPDesc.getText().trim();

                if (proposalText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please write your proposal before submitting!");
                    return;
                }

                try {
                    // Guard duplicate applications
                    if (ProposalManager.alreadyApplied(freelancerUsername, jobTitle)) {
                        JOptionPane.showMessageDialog(null,
                                "You have already applied for this job!");
                        return;
                    }

                    ProposalManager.saveProposal(
                            freelancerUsername,
                            jobTitle,
                            clientUsername,
                            proposalText
                    );

                    JOptionPane.showMessageDialog(null, "Applied successfully!");
                    dispose();
                    new JobDetailsFrame(
                            freelancerUsername,
                            job,
                            fullSector,
                            subCategory,
                            parentCategory,
                            "freelancer",
                            "listings"
                    );

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving proposal: " + ex.getMessage());
                }
            }
        });

        // ===== ADDING EVERYTHING =====
        add(title);
        add(jobLabel);
        add(fLPDesc);
        add(backBtn);
        add(submitBtn);

        setVisible(true);
    }
}
