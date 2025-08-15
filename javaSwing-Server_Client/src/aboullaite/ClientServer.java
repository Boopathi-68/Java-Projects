package aboullaite;

import javax.swing.*;

public class ClientServer {

    public static void main(String[] args) {
        Object[] selectionValues = {"Server", "Client"};
        String initialSelection = "Server";

        Object selection = JOptionPane.showInputDialog(
                null,
                "Login as : ",
                "MyChatApp",
                JOptionPane.QUESTION_MESSAGE,
                null,
                selectionValues,
                initialSelection
        );

        if (selection == null) {
            System.exit(0);
        }

        if (selection.equals("Server")) {
            String[] arguments = new String[]{};
            MultiThreadChatServerSync.main(arguments);
        } else if (selection.equals("Client")) {
            String IPServer = JOptionPane.showInputDialog("Enter the Server IP address");
            if (IPServer != null && !IPServer.trim().isEmpty()) {
                String[] arguments = new String[]{IPServer};
                ChatClient.main(arguments);
            }
        }
    }
}
