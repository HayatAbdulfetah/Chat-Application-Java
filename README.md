JAVA SOCKET PROGRAMMING – CHAT APPLICATION
=========================================

1. Project Title
----------------
Multi-Client Chat Application using Java Socket Programming

2. Project Description
----------------------
This project is a simple client-server chat application developed using Java.
It uses TCP socket programming to allow multiple clients to communicate with
each other through a central server.

The server handles multiple clients simultaneously using multi-threading.
Each client has a graphical user interface (GUI) built using Java Swing.

3. Technologies Used
--------------------
- Programming Language: Java
- Networking: TCP Sockets
- GUI: Java Swing
- Concurrency: Java Threads
- IDE: VS Code
- OS: Windows

4. Project Architecture
-----------------------
- ChatServer.java:
  Acts as the server. It listens for client connections and creates a new
  thread for each connected client.

- ChatClient.java:
  Acts as the client application. It provides a GUI that allows users to
  send and receive messages from the server.

5. Features
-----------
- TCP-based client-server communication
- Multi-client support using threads
- Two-way communication (client ↔ server)
- Graphical User Interface (GUI)
- Real-time message broadcasting

6. How to Compile
-----------------
Open PowerShell and navigate to the project folder:

cd "C:\Users\Hayat\Documents\Chat Application"

Compile the files:

"C:\Program Files\Java\jdk-17\bin\javac.exe" ChatServer.java
"C:\Program Files\Java\jdk-17\bin\javac.exe" ChatClient.java

7. How to Run
-------------
Step 1: Start the server
------------------------
"C:\Program Files\Java\jdk-17\bin\java.exe" ChatServer

Step 2: Start the client (in a new PowerShell window)
-----------------------------------------------------
"C:\Program Files\Java\jdk-17\bin\java.exe" ChatClient

Multiple clients can be started by opening new PowerShell windows and running
the ChatClient again.

8. Usage Instructions
---------------------
- Enter your name when prompted
- Type messages in the text field at the bottom
- Click the Send button or press Enter to send a message
- Messages from all clients appear in real-time

9. Conclusion
-------------
This project demonstrates the basic concepts of Java socket programming,
multi-threading, and GUI development. It fulfills all requirements of a
socket-based client-server application with proper communication and concurrency.
