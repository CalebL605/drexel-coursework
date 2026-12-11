import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain {
    // Attribute to define the port number for the server to listen on
    private static final int PORT = 8080;

    // Main method to start the server
    public static void main(String[] args) {
        // Create an instance of EquationLog to store the equations received from clients
        EquationLog log = new EquationLog();

        // Create a server socket to listen for incoming client connections
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Calculator Server started on port " + PORT);
            System.out.println("Waiting for client connections...");

            // Continuously accept client connections and handle them in separate threads
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress());
                ClientHandler handler = new ClientHandler(clientSocket, log);
                handler.start();
            }
        } catch (IOException e) {
            // Handle any IO exceptions that may occur during server operation
            System.out.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}