package javaapplication17;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame(String adminUsername) {

        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Admin Dashboard");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== READ ADMIN DETAILS FROM admin.txt =====
        String adminDesc = "";
        try {
            java.io.File file = new java.io.File("admin.txt");
            if (file.exists()) {
                try (java.io.BufferedReader br
                        = new java.io.BufferedReader(new java.io.FileReader(file))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] parts = line.trim().split(",", 3);
                        if (parts.length >= 1 && parts[0].trim().equals(adminUsername)) {
                            adminDesc = parts.length >= 3 ? parts[2].trim() : "";
                            break;
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }

        // ===== READ COMMISSION BALANCE =====
        double commissionBalance = 0;
        try {
            commissionBalance = BalanceManager.getBalance(adminUsername);
        } catch (Exception ignored) {
        }

        // ===== SECTOR TREE (view-only — same as ClientDashboardFrame) =====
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
                
                new JobListingsFrame(adminUsername, fullSector, nodeName, parentName, "client");
            });
        });

        // ===== PROFILE CIRCLE =====
        SFGBox circle = new SFGBox(75, fc, bgc);
        circle.setBounds(50, 40, 80, 80);

        // ===== USERNAME LABEL =====
        JLabel nameLbl = new JLabel(adminUsername);
        nameLbl.setBounds(150, 48, 400, 40);
        nameLbl.setForeground(fc);
        nameLbl.setFont(new Font("Monospaced", Font.BOLD, 26));

        // ===== ADMIN BADGE =====
        JLabel badgeLbl = new JLabel("[ ADMIN ]");
        badgeLbl.setBounds(150, 88, 200, 28);
        badgeLbl.setForeground(fc.darker());
        badgeLbl.setFont(new Font("Monospaced", Font.PLAIN, 16));

        // ===== USER INFO BOX =====
        SFGBox box1 = new SFGBox(15, fc, bgc);
        box1.setBounds(20, 10, 700, 300);

        // ===== BALANCE LABEL =====
        final double[] currentBalance = {commissionBalance};
        JLabel balanceLbl = new JLabel(String.format("Commission Balance: $%.2f", commissionBalance));
        balanceLbl.setBounds(35, 200, 650, 40);
        balanceLbl.setForeground(fc);
        balanceLbl.setFont(new Font("Monospaced", Font.BOLD, 18));

        // ===== DESCRIPTION BOX =====
        SFGBox box2 = new SFGBox(15, fc, bgc);
        box2.setBounds(20, 340, 1030, 470);

        // ===== DESCRIPTION LABEL =====
        JLabel descHeader = new JLabel("Description");
        descHeader.setBounds(40, 355, 300, 30);
        descHeader.setForeground(fc.darker());
        descHeader.setFont(new Font("Monospaced", Font.BOLD, 16));

        // ===== DESCRIPTION AREA =====
        final String finalAdminDesc = adminDesc;
        JTextArea descArea = new JTextArea(finalAdminDesc.isEmpty() ? "No description set." : finalAdminDesc);
        descArea.setBounds(40, 390, 990, 300);
        descArea.setForeground(fc);
        descArea.setOpaque(false);
        descArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setEditable(false);

        // ===== SECTOR TREE BOX =====
        SFGBox box3 = new SFGBox(15, fc, bgc);
        box3.setBounds(1080, 10, 500, 800);

        // ===== COMMISSION HISTORY BUTTON =====
        SFGButton historyBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Commission History");
        historyBtn.setBounds(750, 10, 300, 135);
        historyBtn.btnText.setBounds(0, -3, 300, 135);
        historyBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new AdminCommissionHistoryFrame(adminUsername);
            }
        });

        // ===== LOGOUT BUTTON =====
        SFGButton logoutBtn = new SFGButton(15, fc, bgc, fc, fc.darker(), "Log Out");
        logoutBtn.setBounds(750, 175, 300, 135);
        logoutBtn.btnText.setBounds(0, -3, 300, 135);
        logoutBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        // ===== ADD EVERYTHING =====
        add(balanceLbl);
        add(nameLbl);
        add(badgeLbl);
        add(descHeader);
        add(descArea);
        add(historyBtn);
        add(logoutBtn);
        add(circle);
        add(tree);
        add(box3);
        add(box2);
        add(box1);

        setVisible(true);
    }
}
