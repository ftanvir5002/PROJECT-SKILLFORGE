package javaapplication17;

import java.io.*;
import java.util.*;

public class RatingManager {

    private static final String FILE = "ratings.txt";

    // Format: freelancerUsername|clientUsername|jobTitle|stars|review
    public static void saveRating(String freelancerUsername, String clientUsername,
            String jobTitle, int stars, String review) throws IOException {

        String clean = review.replace("|", " ").replace("\n", " ").replace("\r", " ").trim();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(freelancerUsername + "|" + clientUsername + "|" + jobTitle
                    + "|" + stars + "|" + clean);
            bw.newLine();
        }
    }

    // Load all ratings for a specific freelancer
    public static List<Map<String, String>> loadRatingsForFreelancer(String freelancerUsername) throws IOException {
        List<Map<String, String>> ratings = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) {
            return ratings;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\|", 5);
                if (parts.length >= 5 && parts[0].trim().equals(freelancerUsername)) {
                    Map<String, String> r = new LinkedHashMap<>();
                    r.put("freelancer", parts[0].trim());
                    r.put("client", parts[1].trim());
                    r.put("jobTitle", parts[2].trim());
                    r.put("stars", parts[3].trim());
                    r.put("review", parts[4].trim());
                    ratings.add(r);
                }
            }
        }
        return ratings;
    }

    // Check if a rating already exists for this job+client+freelancer combo
    public static boolean alreadyRated(String freelancerUsername, String clientUsername,
            String jobTitle) throws IOException {
        File file = new File(FILE);
        if (!file.exists()) {
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\|", 5);
                if (parts.length >= 3
                        && parts[0].trim().equals(freelancerUsername)
                        && parts[1].trim().equals(clientUsername)
                        && parts[2].trim().equals(jobTitle)) {
                    return true;
                }
            }
        }
        return false;
    }
}
