package javaapplication17;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FreelancerProfileManager {

    public static void saveAccount(String username,
            String description, String sector, int activeJobs, int totalJobs)
            throws IOException {

        String filePath = username + ".txt";

        File folder = new File("freelancers");

        if (!folder.exists()) {
            folder.mkdir();
        }

        File file = new File(folder, filePath);

        // overwrite file instead of appending
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            bw.write(username + ","
                    + description + ","
                    + sector + ","
                    + activeJobs + ","
                    + totalJobs
            );

            bw.newLine();
        }
    }
}
