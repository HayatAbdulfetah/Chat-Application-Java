import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class ChatClient extends JFrame {

    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;

    private JTextArea chatArea;
    private JTextField messageField;
    private JButton sendButton;

    public ChatClient() {
        // Ask for name
        String name = JOptionPane.showInputDialog(
                this, "Enter your name:");
        if (name == null || name.trim().isEmpty()) {
            System.exit(0);
        }

        setTitle("Chat Client - " + name);
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // UI Components
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);

        try {
            socket = new Socket("localhost", 5000);
            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());

            // Send name to server
            dos.writeUTF(name);

            // Receive messages (thread)
            new Thread(() -> {
                try {
                    while (true) {
                        chatArea.append(dis.readUTF() + "\n");
                    }
                } catch (Exception e) {
                    chatArea.append("Disconnected from server.\n");
                }
            }).start();

            // Send message on button click
            sendButton.addActionListener(e -> sendMessage());
            messageField.addActionListener(e -> sendMessage());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to connect to server");
            System.exit(0);
        }
    }

    private void sendMessage() {
        try {
            String msg = messageField.getText();
            if (!msg.trim().isEmpty()) {
                dos.writeUTF(msg);
                messageField.setText("");
            }
        } catch (Exception e) {
            chatArea.append("Error sending message\n");
        }
    }

    public static void main(String[] args) {
        new ChatClient();
    }
}
