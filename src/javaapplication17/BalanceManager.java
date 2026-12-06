package javaapplication17;

import java.io.*;
import java.util.*;

public class BalanceManager {

    private static final String FILE = "balances.txt";

    // Returns balance for a username, 0.0 if not found
    public static double getBalance(String username) throws IOException {
        File file = new File(FILE);
        if (!file.exists()) {
            return 0.0;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\|");
                if (parts.length >= 2 && parts[0].trim().equals(username)) {
                    return Double.parseDouble(parts[1].trim());
                }
            }
        }
        return 0.0;
    }

    // Sets balance for a username (creates or overwrites entry)
    public static void setBalance(String username, double amount) throws IOException {
        File file = new File(FILE);
        List<String> lines = new ArrayList<>();
        boolean found = false;

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.trim().split("\\|");
                    if (parts.length >= 2 && parts[0].trim().equals(username)) {
                        lines.add(username + "|" + String.format("%.2f", amount));
                        found = true;
                    } else {
                        lines.add(line);
                    }
                }
            }
        }

        if (!found) {
            lines.add(username + "|" + String.format("%.2f", amount));
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        }
    }

    // Adds amount to existing balance
    public static void deposit(String username, double amount) throws IOException {
        double current = getBalance(username);
        setBalance(username, current + amount);
    }

    /**
     * Transfers amount from client to freelancer with a 10% admin commission. -
     * Deducts full amount from client - Credits 90% to freelancer - Credits 10%
     * to the first admin found in admin.txt - Logs the commission in
     * commission_log.txt
     *
     * @param fromUsername the client paying
     * @param toUsername the freelancer receiving
     * @param amount total payment amount
     * @param jobTitle job this payment is for (used in commission log)
     */
    public static void transfer(String fromUsername, String toUsername,
            double amount, String jobTitle) throws IOException {

        double fromBal = getBalance(fromUsername);
        if (fromBal < amount) {
            throw new IllegalStateException("Insufficient balance.");
        }

        double commission = amount * 0.10;
        double freelancerCut = amount * 0.90;

        // Deduct full amount from client
        setBalance(fromUsername, fromBal - amount);

        // Credit freelancer 90%
        deposit(toUsername, freelancerCut);

        // Find first admin and credit 10%
        String adminUsername = getFirstAdminUsername();
        if (adminUsername != null) {
            deposit(adminUsername, commission);
            CommissionManager.logCommission(
                    adminUsername, fromUsername, toUsername,
                    jobTitle, amount, commission);
        }
    }

    /**
     * Legacy overload kept for any existing callers that don't pass jobTitle.
     * Uses "Unknown Job" as the job title in the commission log.
     */
    public static void transfer(String fromUsername, String toUsername,
            double amount) throws IOException {
        transfer(fromUsername, toUsername, amount, "Unknown Job");
    }

    // ── helpers ──────────────────────────────────────────────────
    private static String getFirstAdminUsername() {
        try {
            File file = new File("admin.txt");
            if (!file.exists()) {
                return null;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String trimmed = line.trim();
                    if (!trimmed.isEmpty()) {
                        String[] parts = trimmed.split(",", 3);
                        if (parts.length >= 1) {
                            return parts[0].trim();
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }
}
