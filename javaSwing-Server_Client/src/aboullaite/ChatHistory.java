package aboullaite;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ChatHistory {
    private static final String HISTORY_FILE = "chat_history.txt";

    public static synchronized void saveMessage(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(HISTORY_FILE, true))) {
            writer.write(message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error saving message: " + e.getMessage());
        }
    }

    public static synchronized List<String> loadMessages() {
        List<String> messages = new ArrayList<>();
        File file = new File(HISTORY_FILE);

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    messages.add(line);
                }
            } catch (IOException e) {
                System.err.println("Error loading history: " + e.getMessage());
            }
        }
        return messages;
    }
}
