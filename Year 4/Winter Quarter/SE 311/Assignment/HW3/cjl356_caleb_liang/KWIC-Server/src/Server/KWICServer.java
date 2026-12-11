package Server;

import Controller.MasterControl;

import java.net.ServerSocket;
import java.net.Socket;

public class KWICServer {
    // The port number the server will listen on
    private static final int PORT = 8080;

    // Main method to start the server
    public static void main(String[] args) {
        // Ensure the arguments are correct
        if (args.length < 1) {
            System.out.println("Usage: java Server.KWICServer <config.properties>");
            return;
        }

        // Get the configuration file path from the command line arguments
        String configFilePath = args[0];

        // Initialize the MasterControl
        MasterControl controller = new MasterControl(configFilePath);

        // Check if MasterControl initialized successfully
        if (!controller.isInitialized()) {
            return;
        }

        // Initialize the ServerLogger
        ServerLogger logger = new ServerLogger("log.txt");

        // Print a message to the console indicating that the server is starting
        System.out.println("Starting KWIC Server on port " + PORT + "...");

        // Start the server and listen for client connections
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(PORT);
            while (true) {
                // Accept a client connection
                Socket clientSocket = serverSocket.accept();

                // Print a message to the console indicating that a client has connected
                System.out.println("Client connected: " + clientSocket.getInetAddress().getHostAddress());

                // Create a new RequestHandler thread to handle the client's request
                RequestHandler handler = new RequestHandler(clientSocket, controller, logger);
                handler.start();
            }
        } catch (Exception e) {
            // Handle any exceptions that occur while starting the server or accepting client connections
            System.out.println("Error accepting client connection");
            e.printStackTrace();
        } finally {
            // Ensure the server socket is closed when the server is stopped
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (Exception e) {
                    System.out.println("Error closing server socket");
                    e.printStackTrace();
                }
            }
        }
    }
}
