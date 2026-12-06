package javaapplication17;

import java.io.*;

public class AccountManager {

    private static final String filePath = "accounts.txt";

    public static void saveAccount(String identifier, String username, String password) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw")) {
            raf.seek(raf.length());
            raf.writeBytes(identifier + "," + username + "," + password + System.lineSeparator());
        }
    }

    public static boolean usernameExists(String username) throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.trim().split(",");

                // check proper format
                if (parts.length >= 3) {

                    String savedUsername = parts[1];

                    if (savedUsername.equals(username)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static boolean login(String username, String password) throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.trim().split(",");

                if (parts.length >= 3) {

                    String savedUsername = parts[1];
                    String savedPassword = parts[2];

                    if (savedUsername.equals(username)
                            && savedPassword.equals(password)) {

                        return true;
                    }
                }
            }
        }

        return false;
    }
}
