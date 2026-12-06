package javaapplication17;

import java.io.*;

public class ClientProfileManager {

    public static void saveAccount(String username, String description, int activeJobs, int totalJobs) throws IOException {

        String filePath = username + ".txt";

        File folder = new File("clients");

        if (!folder.exists()) {
            folder.mkdir();
        }

        File file = new File(folder, filePath);

        // overwrite file instead of appending
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            bw.write(
                    username + ","
                    + description + ","
                    + activeJobs + ","
                    + totalJobs
            );

            bw.newLine();
        }
    }
}
