package javaapplication17;

import java.io.*;
import java.util.*;

public class MessageManager {

    private static final String FILE = "messages.txt";

    public static void sendMessage(String jobTitle, String client,
            String freelancer, String sender, String message) throws IOException {

        String clean = message.replace("|", " ").replace("\n", " ");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(jobTitle + "|" + client + "|" + freelancer + "|"
                    + sender + "|" + clean + "|" + System.currentTimeMillis());
            bw.newLine();
        }
    }

    public static List<Map<String, String>> loadChat(
            String jobTitle,
            String client,
            String freelancer
    ) throws IOException {

        List<Map<String, String>> messages
                = new ArrayList<>();

        File file = new File(FILE);

        if (!file.exists()) {
            return messages;
        }

        try (BufferedReader br
                = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] p = line.split("\\|");

                if (p.length < 6) {
                    continue;
                }

                String savedJob = p[0];
                String savedClient = p[1];
                String savedFreelancer = p[2];

                if (savedJob.equals(jobTitle)
                        && savedClient.equals(client)
                        && savedFreelancer.equals(freelancer)) {

                    Map<String, String> map
                            = new LinkedHashMap<>();

                    map.put("sender", p[3]);
                    map.put("message", p[4]);

                    messages.add(map);
                }
            }
        }

        return messages;
    }

    public static List<Map<String, String>> loadConversations(String username, String role)
            throws IOException {

        Map<String, Map<String, String>> latest = new LinkedHashMap<>();

        File file = new File(FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] p = line.split("\\|");
                if (p.length < 6) {
                    continue;
                }

                String job = p[0];
                String client = p[1];
                String freelancer = p[2];
                String sender = p[3];
                String msg = p[4];

                boolean match
                        = username.equals(client) || username.equals(freelancer);

                if (!match) {
                    continue;
                }

                String otherUser = username.equals(client) ? freelancer : client;

                String key = job + "|" + otherUser;

                Map<String, String> chat = new LinkedHashMap<>();
                chat.put("jobTitle", job);
                chat.put("otherUser", otherUser);
                chat.put("lastMessage", msg);

                latest.put(key, chat);
            }
        }

        return new ArrayList<>(latest.values());
    }
}
