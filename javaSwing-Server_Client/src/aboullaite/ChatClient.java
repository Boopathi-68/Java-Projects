package aboullaite;

import java.io.*;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatClient {

    private static String userName;
    private static PrintWriter out;
    private static BufferedReader in;
    private static JFrame frame = new JFrame("MyChatApp - Client");
    private static JTextField textField = new JTextField(50);
    private static JTextArea messageArea = new JTextArea(16, 50);
    private static File historyFile = new File("chat_history.txt");

    public static void main(String[] args) {
        String serverAddress = args[0]; // From ClientServer.java
        try {
            Socket socket = new Socket(serverAddress, 9001);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // Ask for username
            userName = JOptionPane.showInputDialog(frame, "Enter your name:", "Username", JOptionPane.PLAIN_MESSAGE);
            out.println(userName + " has joined the chat.");

            // UI setup
            textField.setEditable(false);
            messageArea.setEditable(false);
            frame.getContentPane().add(textField, BorderLayout.SOUTH);
            frame.getContentPane().add(new JScrollPane(messageArea), BorderLayout.CENTER);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            // Load old history
            loadChatHistory();

            // Send message on Enter key
            textField.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String message = textField.getText();
                    if (!message.trim().isEmpty()) {
                        out.println(userName + ": " + message);
                        saveChatHistory(userName + ": " + message);
                    }
                    textField.setText("");
                }
            });

            // Enable sending messages after connection
            textField.setEditable(true);

            // Read messages from server
            String line;
            while ((line = in.readLine()) != null) {
                messageArea.append(line + "\n");
                saveChatHistory(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveChatHistory(String message) {
        try (FileWriter fw = new FileWriter(historyFile, true)) {
            fw.write(message + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadChatHistory() {
        if (historyFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(historyFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    messageArea.append(line + "\n");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
