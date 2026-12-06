package javaapplication17;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JobManager {

    private static final String FILE_PATH = "jobs.txt";

    public static void saveJob(String title, String description, String budget,
            String sector, String day, String month, String year,
            String username) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(FILE_PATH, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(username + "|"
                    + title + "|"
                    + description + "|"
                    + budget + "|"
                    + sector + "|"
                    + day + "/"
                    + month + "/"
                    + year + System.lineSeparator());
        }
    }

    public static List<Map<String, String>> loadJobsBySector(String sector) throws IOException {
        List<Map<String, String>> jobs = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return jobs;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            String prevLine = null;
            while ((line = br.readLine()) != null) {
                if (line.equals(prevLine)) {
                    break;
                }
                prevLine = line;

                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                String[] parts = trimmed.split("\\|");

                if (parts.length >= 6) {
                    String savedSector = parts[4].trim();

                    System.out.println("Saved sector: [" + savedSector + "]");
                    System.out.println("Looking for:  [" + sector + "]");
                    System.out.println("Match: " + savedSector.equals(sector));

                    if (savedSector.equals(sector)) {
                        Map<String, String> job = new LinkedHashMap<>();
                        job.put("postedBy", parts[0].trim());
                        job.put("title", parts[1].trim());
                        job.put("description", parts[2].trim());
                        job.put("budget", parts[3].trim());
                        job.put("sector", parts[4].trim());
                        job.put("deadline", parts[5].trim());
                        jobs.add(job);
                    }
                }
            }
        }
        return jobs;
    }
    
    public static Map<String, String> findJob(String jobTitle, String clientUsername) {
        try {
            java.io.File file = new java.io.File("jobs.txt");
            if (!file.exists()) return null;
            try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.trim().split("\\|");
                    if (parts.length >= 6
                            && parts[0].trim().equals(clientUsername)
                            && parts[1].trim().equals(jobTitle)) {
                        java.util.Map<String, String> job = new java.util.LinkedHashMap<>();
                        job.put("postedBy",    parts[0].trim());
                        job.put("title",       parts[1].trim());
                        job.put("description", parts[2].trim());
                        job.put("budget",      parts[3].trim());
                        job.put("sector",      parts[4].trim());
                        job.put("deadline",    parts[5].trim());
                        return job;
                    }
                }
            }
        } catch (Exception ignored) {}
        return null;
    }
}


