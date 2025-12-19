import java.net.*;
import java.io.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class ChatServer {

    // Store all connected clients
    static Vector<ClientHandler> clients = new Vector<>();

    // File to save chat history
    static FileWriter chatFile;

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            chatFile = new FileWriter("chat_history.txt", true);

            System.out.println("Chat Server started on port 5000...");

            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler handler = new ClientHandler(socket);
                clients.add(handler);
                handler.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Broadcast message to all clients
    static void broadcast(String message) {
        try {
            chatFile.write(message + "\n");
            chatFile.flush();

            for (ClientHandler client : clients) {
                client.dos.writeUTF(message);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// Thread for each client
class ClientHandler extends Thread {

    Socket socket;
    DataInputStream dis;
    DataOutputStream dos;
    String name;

    ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());

            // Get client name
            dos.writeUTF("Enter your name:");
            name = dis.readUTF();

            ChatServer.broadcast(time() + " 🔔 " + name + " joined the chat");

            String message;
            while (true) {
                message = dis.readUTF();
                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                String fullMsg =
                        time() + " " + name + ": " + message;
                ChatServer.broadcast(fullMsg);
            }

            ChatServer.broadcast(time() + " 🔕 " + name + " left the chat");
            ChatServer.clients.remove(this);
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Timestamp
    String time() {
        return new SimpleDateFormat("[HH:mm:ss]").format(new Date());
    }
}
