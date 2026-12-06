package javaapplication17;

import java.io.*;
import java.util.*;
 
public class AdminManager {
 
    private static final String FILE = "admin.txt";
 
    // Format per line: username,password,description
    public static boolean isAdminUsername(String username) throws IOException {
        File file = new File(FILE);
        if (!file.exists()) return false;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;
                String[] parts = trimmed.split(",", 3);
                if (parts.length >= 1 && parts[0].trim().equals(username)) {
                    return true;
                }
            }
        }
        return false;
    }
 
    // Returns null if login fails, otherwise returns the admin's details map
    public static Map<String, String> login(String username, String password) throws IOException {
        File file = new File(FILE);
        if (!file.exists()) return null;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;
                String[] parts = trimmed.split(",", 3);
                if (parts.length >= 2
                        && parts[0].trim().equals(username)
                        && parts[1].trim().equals(password)) {
                    Map<String, String> info = new LinkedHashMap<>();
                    info.put("username", parts[0].trim());
                    info.put("description", parts.length >= 3 ? parts[2].trim() : "");
                    return info;
                }
            }
        }
        return null;
    }
}
