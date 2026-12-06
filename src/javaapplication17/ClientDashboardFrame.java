package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

public class ClientDashboardFrame extends JFrame {

    String username;

    public ClientDashboardFrame(String username) {
        this.username = username;
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Client Dashboard");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== SECTOR TREE =====
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Job Sectors");

        DefaultMutableTreeNode web = new DefaultMutableTreeNode("Web Development");
        web.add(new DefaultMutableTreeNode("Frontend Development"));
        web.add(new DefaultMutableTreeNode("Backend Development"));
        web.add(new DefaultMutableTreeNode("Full Stack Development"));
        web.add(new DefaultMutableTreeNode("Wordpress Development"));
        web.add(new DefaultMutableTreeNode("E-Commerce Development"));

        DefaultMutableTreeNode mAD = new DefaultMutableTreeNode("Mobile App Development");
        mAD.add(new DefaultMutableTreeNode("Android Development"));
        mAD.add(new DefaultMutableTreeNode("iOS Development"));
        mAD.add(new DefaultMutableTreeNode("Flutter Development"));
        mAD.add(new DefaultMutableTreeNode("React Native Development"));
        mAD.add(new DefaultMutableTreeNode("Mobile UI/UX Design"));

        DefaultMutableTreeNode gD = new DefaultMutableTreeNode("Graphics Design");
        gD.add(new DefaultMutableTreeNode("Logo Design"));
        gD.add(new DefaultMutableTreeNode("Brand Identity Design"));
        gD.add(new DefaultMutableTreeNode("Social Media Design"));
        gD.add(new DefaultMutableTreeNode("Packaging Design"));
        gD.add(new DefaultMutableTreeNode("Print Design"));

        DefaultMutableTreeNode wnT = new DefaultMutableTreeNode("Writing & Translation");
        wnT.add(new DefaultMutableTreeNode("Copywriting"));
        wnT.add(new DefaultMutableTreeNode("Content Writing"));
        wnT.add(new DefaultMutableTreeNode("Technical Writing"));
        wnT.add(new DefaultMutableTreeNode("Translation"));
        wnT.add(new DefaultMutableTreeNode("Proofreading & Editing"));

        DefaultMutableTreeNode dM = new DefaultMutableTreeNode("Digital Marketing");
        dM.add(new DefaultMutableTreeNode("SEO"));
        dM.add(new DefaultMutableTreeNode("Social Media Marketing"));
        dM.add(new DefaultMutableTreeNode("Email Marketing"));
        dM.add(new DefaultMutableTreeNode("PPC Advertising"));
        dM.add(new DefaultMutableTreeNode("Affiliate Marketing"));

        DefaultMutableTreeNode vnA = new DefaultMutableTreeNode("Video & Animation");
        vnA.add(new DefaultMutableTreeNode("Video Editing"));
        vnA.add(new DefaultMutableTreeNode("Motion Graphics"));
        vnA.add(new DefaultMutableTreeNode("2D Animation"));
        vnA.add(new DefaultMutableTreeNode("3D Animation"));
        vnA.add(new DefaultMutableTreeNode("VFX"));

        DefaultMutableTreeNode bnF = new DefaultMutableTreeNode("Business & Finance");
        bnF.add(new DefaultMutableTreeNode("Accounting"));
        bnF.add(new DefaultMutableTreeNode("Financial Analysis"));
        bnF.add(new DefaultMutableTreeNode("Business Consulting"));
        bnF.add(new DefaultMutableTreeNode("Virtual Assistance"));
        bnF.add(new DefaultMutableTreeNode("Project Management"));

        DefaultMutableTreeNode cnI = new DefaultMutableTreeNode("Cybersecurity & IT");
        cnI.add(new DefaultMutableTreeNode("Network Security"));
        cnI.add(new DefaultMutableTreeNode("Ethical Hacking"));
        cnI.add(new DefaultMutableTreeNode("Cloud Computing"));
        cnI.add(new DefaultMutableTreeNode("System Administration"));
        cnI.add(new DefaultMutableTreeNode("Technical Support"));

        root.add(web);
        root.add(mAD);
        root.add(gD);
        root.add(wnT);
        root.add(dM);
        root.add(vnA);
        root.add(bnF);
        root.add(cnI);

        SFGTree tree = new SFGTree(root, bgc, fc, new Font("Monospaced", Font.BOLD, 14));
        tree.setBounds(1100, 30, 460, 760);

        // ===== TRAVERSE SECTORS =====
        tree.getTree().addTreeSelectionListener(e -> {
            DefaultMutableTreeNode selectedNode
                    = (DefaultMutableTreeNode) tree.getTree().getLastSelectedPathComponent();

            if (selectedNode == null || selectedNode.isRoot() || !selectedNode.isLeaf()) {
                return;
            }

            String nodeName = selectedNode.toString();
            String parentName = selectedNode.getParent().toString();
            String fullSector = parentName + " > " + nodeName;

            SwingUtilities.invokeLater(() -> {
                dispose();
                new JobListingsFrame(username, fullSector, nodeName, parentName, "client");
            });
        });

        // ===== READ CLIENT DETAILS =====
        String name = "";
        String cDesc = "";
        int activeJobs = 0;
        int totalJobs = 0;
        double balance = 0.0;
        try { balance = BalanceManager.getBalance(username); } catch (Exception ignored) {}

        File file = new File("clients", username + ".txt");
        if (!file.exists()) {
            JOptionPane.showMessageDialog(null, "Error: Client details not found");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            String prevLine = null;
            while ((line = br.readLine()) != null) {
                if (line.equals(prevLine)) {
                    break;
                }
                prevLine = line;
                String[] parts = line.trim().split(",");
                if (parts.length >= 2) {
                    name = parts[0];
                    cDesc = parts[1];
                    if (parts.length >= 4) {
                        activeJobs = Integer.parseInt(parts[2]);
                        totalJobs = Integer.parseInt(parts[3]);
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error reading client details: " + e.getMessage());
        }

        // ===== USERNAME LABEL =====
        JLabel clientUserLabel = new JLabel(name);
        clientUserLabel.setBounds(150, 48, 255, 60);
        clientUserLabel.setForeground(fc);
        clientUserLabel.setOpaque(false);
        clientUserLabel.setFont(new Font("Monospaced", Font.PLAIN, 25));

        // ===== DESCRIPTION =====
        JTextArea desc = new JTextArea(cDesc);
        desc.setBounds(40, 360, 990, 200);
        desc.setForeground(fc);
        desc.setOpaque(false);
        desc.setFont(new Font("Monospaced", Font.PLAIN, 20));
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);

        // ===== USER BOX =====
        SFGBox box1 = new SFGBox(15, fc, bgc);
        box1.setBounds(20, 10, 700, 300);

        // ===== SECTOR TREE BOX =====
        SFGBox box2 = new SFGBox(15, fc, bgc);
        box2.setBounds(1080, 10, 500, 800);

        // ===== DESCRIPTION BOX =====
        SFGBox box3 = new SFGBox(15, fc, bgc);
        box3.setBounds(20, 340, 1030, 470);

        // ===== PROFILE CIRCLE =====
        SFGBox circle = new SFGBox(75, fc, bgc);
        circle.setBounds(50, 40, 80, 80);

        // ===== ACTIVE PROJECTS LABEL =====
        JLabel acpL = new JLabel("Active Projects: " + activeJobs);
        acpL.setBounds(35, 200, 200, 60);
        acpL.setForeground(fc);
        acpL.setOpaque(false);
        acpL.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== TOTAL JOBS POSTED LABEL =====
        JLabel tjpL = new JLabel("Total jobs posted: " + totalJobs);
        tjpL.setBounds(35, 250, 220, 60);
        tjpL.setForeground(fc);
        tjpL.setOpaque(false);
        tjpL.setFont(new Font("Monospaced", Font.PLAIN, 18));

        // ===== BALANCE LABEL =====
        final double[] currentBalance = {balance};
        JLabel balanceLbl = new JLabel(String.format("Balance: $%.2f", balance));
        balanceLbl.setBounds(345, 200, 300, 60);
        balanceLbl.setForeground(fc);
        balanceLbl.setOpaque(false);
        balanceLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

        // ===== DEPOSIT FIELD =====
        SFGTextField depositField = new SFGTextField(15, "  Amount (USD)");
        depositField.setBounds(345, 255, 220, 40);
        depositField.setBackground(bgc);
        depositField.setForeground(fc);

        // ===== DEPOSIT BUTTON =====
        SFGButton depositBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Deposit");
        depositBtn.setBounds(570, 255, 130, 40);
        depositBtn.btnText.setBounds(0, 0, 130, 40);
        depositBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String txt = depositField.getText().trim();
                try {
                    double amount = Double.parseDouble(txt);
                    if (amount <= 0) { JOptionPane.showMessageDialog(null, "Enter a positive amount."); return; }
                    BalanceManager.deposit(username, amount);
                    currentBalance[0] += amount;
                    balanceLbl.setText(String.format("Balance: $%.2f", currentBalance[0]));
                    depositField.setText("");
                    JOptionPane.showMessageDialog(null, String.format("$%.2f deposited!", amount));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Deposit error: " + ex.getMessage());
                }
            }
        });

        // ===== POST JOBS BUTTON =====
        SFGButton postJobsBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Post Jobs");
        postJobsBtn.setBounds(750, 10, 300, 80);
        postJobsBtn.btnText.setBounds(20, 13, 250, 50);
        postJobsBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new PostJobFormFrame(ClientDashboardFrame.this, username);
            }
        });

        // ===== PENDING PROPOSALS BUTTON — now wired =====
        SFGButton pendingProBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Pending Proposals");
        pendingProBtn.setBounds(750, 120, 300, 80);
        pendingProBtn.btnText.setBounds(25, 12, 250, 50);
        pendingProBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new PendingProposalsFrame(username);
            }
        });

        // ===== MESSAGES BUTTON =====
        SFGButton msgInbBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Messages");
        msgInbBtn.setBounds(750, 230, 300, 80);
        msgInbBtn.btnText.setBounds(25, 12, 250, 50);
        msgInbBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new ClientMessagesListFrame(username);
            }
        });

        // ===== ACTIVE JOBS BUTTON =====
        SFGButton activeJobsBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Active Jobs");
        activeJobsBtn.setBounds(710, 710, 320, 80);
        activeJobsBtn.btnText.setBounds(0, 0, 320, 80);
        activeJobsBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new ActiveJobsFrame(username, "client");
            }
        });

        // ===== LOGOUT BUTTON =====
        SFGButton logoutBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Log Out");
        logoutBtn.setBounds(40, 710, 320, 80);
        logoutBtn.btnText.setBounds(0, 0, 320, 80);
        logoutBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        // ===== POSTED JOBS BUTTON — new, right of logout =====
        SFGButton postedJobsBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Posted Jobs");
        postedJobsBtn.setBounds(375, 710, 320, 80);
        postedJobsBtn.btnText.setBounds(0, 0, 320, 80);
        postedJobsBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new PostedJobsFrame(username);
            }
        });

        // ===== ADDING EVERYTHING =====
        add(postedJobsBtn);
        add(activeJobsBtn);
        add(desc);
        add(clientUserLabel);
        add(tree);
        add(circle);
        add(acpL);
        add(tjpL);
        add(balanceLbl);
        add(depositField);
        add(depositBtn);
        add(logoutBtn);
        add(box1);
        add(box2);
        add(box3);
        add(postJobsBtn);
        add(pendingProBtn);
        add(msgInbBtn);

        setVisible(true);
    }
}
