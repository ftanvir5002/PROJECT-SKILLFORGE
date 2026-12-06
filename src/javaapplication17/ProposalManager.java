package javaapplication17;

import java.io.*;
import java.util.*;

public class ProposalManager {

    private static final String FILE_PATH = "proposals.txt";

    // Save a proposal: freelancerUsername|jobTitle|clientUsername|proposalText
    public static void saveProposal(String freelancerUsername, String jobTitle,
            String clientUsername, String proposalText) throws IOException {

        // Sanitize proposal text — replace newlines and pipe chars so the flat
        // file format stays intact.
        String sanitized = proposalText
                .replace("|", " ")
                .replace("\n", " ")
                .replace("\r", " ")
                .trim();

        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(
                    freelancerUsername + "|"
                    + jobTitle + "|"
                    + clientUsername + "|"
                    + sanitized + "|pending"
                    + System.lineSeparator()
            );
        }
    }

    // Load all proposals where the clientUsername matches (for Pending Proposals)
    public static List<Map<String, String>> loadProposalsByClient(String clientUsername) throws IOException {
        List<Map<String, String>> proposals = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return proposals;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                String[] parts = trimmed.split("\\|", 5);
                if (parts.length >= 5) {
                    String savedClient = parts[2].trim();
                    if (savedClient.equals(clientUsername)) {
                        Map<String, String> p = new LinkedHashMap<>();
                        p.put("freelancer", parts[0].trim());
                        p.put("jobTitle", parts[1].trim());
                        p.put("client", parts[2].trim());
                        p.put("proposal", parts[3].trim());
                        p.put("status", parts[4].trim());
                        proposals.add(p);
                    }
                }
            }
        }
        return proposals;
    }

    public static List<Map<String, String>> loadProposalsByFreelancer(String freelancerUsername) throws IOException {
        List<Map<String, String>> proposals = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return proposals;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                String[] parts = trimmed.split("\\|", 5);
                if (parts.length >= 5) {
                    String savedFreelancer = parts[0].trim();  // fix: check column 0, not column 2
                    if (savedFreelancer.equals(freelancerUsername)) {
                        Map<String, String> p = new LinkedHashMap<>();
                        p.put("freelancer", parts[0].trim());
                        p.put("jobTitle", parts[1].trim());
                        p.put("client", parts[2].trim());
                        p.put("proposal", parts[3].trim());
                        p.put("status", parts[4].trim());
                        proposals.add(p);
                    }
                }
            }
        }
        return proposals;
    }

    // Check whether a freelancer already applied for a specific job
    public static boolean alreadyApplied(String freelancerUsername, String jobTitle) throws IOException {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\|", 4);
                if (parts.length >= 2
                        && parts[0].trim().equals(freelancerUsername)
                        && parts[1].trim().equals(jobTitle)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void updateProposalStatus(
            String freelancerUsername,
            String jobTitle,
            String clientUsername,
            String newStatus
    ) throws IOException {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\|", 5);

                if (parts.length >= 5) {

                    String fl = parts[0].trim();
                    String jt = parts[1].trim();
                    String cl = parts[2].trim();

                    if (fl.equals(freelancerUsername)
                            && jt.equals(jobTitle)
                            && cl.equals(clientUsername)) {

                        parts[4] = newStatus;

                        line = String.join("|", parts);
                    }
                }

                updatedLines.add(line);
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            for (String l : updatedLines) {
                bw.write(l);
                bw.newLine();
            }
        }
    }
}
