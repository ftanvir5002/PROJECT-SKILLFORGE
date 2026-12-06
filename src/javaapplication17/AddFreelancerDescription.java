package javaapplication17;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class AddFreelancerDescription extends JFrame {

    private String username;

    public AddFreelancerDescription(String username) throws IOException {
        this.username = username;
        AttributesAndTexts ant = new AttributesAndTexts();
        Color bgc = Color.decode(ant.bgColor);
        Color fc = Color.decode(ant.chColor);

        setTitle("Role");
        setSize(1600, 900);
        getContentPane().setBackground(bgc);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TITLE =====
        JLabel title = new JLabel("Add your description and portfolio");
        title.setBounds(450, 30, 800, 60);
        title.setForeground(fc);
        title.setFont(new Font("Monospaced", Font.BOLD, 36));

        // ===== CLIENT DESCRIPTION FIELD =====
        SFGTFNonCentered fLDesc = new SFGTFNonCentered(15, "  Add your description");
        fLDesc.setBounds(35, 130, 1530, 560);
        fLDesc.setBackground(bgc);
        fLDesc.setForeground(fc);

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
        dropdown.setBounds(230, 735, 250, 35);

        // ===== SUBMIT BUTTON =====
        SFGButton submitBtn = new SFGButton(
                10,
                fc,
                bgc,
                fc,
                fc.darker(),
                "Submit"
        );
        submitBtn.setBounds(35, 100, 100, 20);
        submitBtn.btnText.setBounds(0, 0, 100, 20);

        submitBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                String fLDescScript = fLDesc.getText().trim();
                String fLUsername = username;
                String sector = dropdown.getSelectedValue();

                try {
                    
                    FreelancerProfileManager.saveAccount(fLUsername, fLDescScript, sector, 0, 0);

                    JOptionPane.showMessageDialog(null, "Description saved successfully!");

                    dispose();
                    new FreelancerDashboardFrame(username);

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving description: " + ex.getMessage());
                }

            }
        });

        // ===== TITLE =====
        JLabel sp = new JLabel("Speciality: ");
        sp.setBounds(35, 720, 180, 60);
        sp.setForeground(fc);
        sp.setFont(new Font("Monospaced", Font.BOLD, 25));

        // ===== ADDING EVERYTHING =====
        add(title);
        add(submitBtn);
        add(fLDesc);
        add(sp);
        add(dropdown);

        setVisible(true);
    }
}
