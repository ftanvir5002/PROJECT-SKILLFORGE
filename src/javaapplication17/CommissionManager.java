package javaapplication17;

import java.io.*;
import java.util.*;

public class CommissionManager {

    private static final String FILE = "commission_log.txt";

    // Format: adminUsername|clientUsername|freelancerUsername|jobTitle|totalAmount|commissionAmount|timestamp
    public static void logCommission(String adminUsername, String clientUsername,
            String freelancerUsername, String jobTitle,
            double totalAmount, double commissionAmount) throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(adminUsername + "|"
                    + clientUsername + "|"
                    + freelancerUsername + "|"
                    + jobTitle + "|"
                    + String.format("%.2f", totalAmount) + "|"
                    + String.format("%.2f", commissionAmount) + "|"
                    + System.currentTimeMillis());
            bw.newLine();
        }
    }

    // Load all commission entries for a given admin username
    public static List<Map<String, String>> loadCommissions(String adminUsername) throws IOException {
        List<Map<String, String>> list = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] parts = trimmed.split("\\|", 7);
                if (parts.length >= 6 && parts[0].trim().equals(adminUsername)) {
                    Map<String, String> entry = new LinkedHashMap<>();
                    entry.put("admin", parts[0].trim());
                    entry.put("client", parts[1].trim());
                    entry.put("freelancer", parts[2].trim());
                    entry.put("jobTitle", parts[3].trim());
                    entry.put("totalAmount", parts[4].trim());
                    entry.put("commission", parts[5].trim());
                    entry.put("timestamp", parts.length >= 7 ? parts[6].trim() : "");
                    list.add(entry);
                }
            }
        }
        return list;
    }

    // Sum all commissions earned by an admin
    public static double getTotalCommission(String adminUsername) throws IOException {
        double total = 0;
        for (Map<String, String> e : loadCommissions(adminUsername)) {
            try {
                total += Double.parseDouble(e.get("commission"));
            } catch (Exception ignored) {
            }
        }
        return total;
    }
}
