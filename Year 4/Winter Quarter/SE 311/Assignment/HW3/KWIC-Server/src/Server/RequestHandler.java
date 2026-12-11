package Server;

import Controller.MasterControl;
import Output.SocketOutputWriter;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

public class RequestHandler extends Thread {
    // Attributes
    private Socket socket;
    private MasterControl masterControl;
    private ServerLogger logger;

    // Constructor
    public RequestHandler(Socket socket, MasterControl masterControl, ServerLogger logger) {
        this.socket = socket;
        this.masterControl = masterControl;
        this.logger = logger;
    }

    // Override the run method to handle client requests
    @Override
    public void run() {
        try {
            // Get I/O streams from the socket
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintStream out = new PrintStream(socket.getOutputStream());

            // Read the keyword search request from the client
            String keyword = in.readLine();

            // Create a SocketOutputWriter to handle output to the client
            SocketOutputWriter outputWriter = new SocketOutputWriter(out);

            // Process the client request using the MasterControl
            masterControl.processKeywordSearch(keyword, outputWriter);
            
            // Log the client request and the result of the keyword search
            logger.logRequest(outputWriter.wasLastSearchSuccessful());
        } catch (Exception e) {
            // Handle any exceptions that occur while processing the client request
            System.out.println("Error handling client: " + socket.getInetAddress().getHostAddress());
            e.printStackTrace();
        } finally {
            // Ensure the socket is closed after handling the request to free up resources
            try {
                socket.close();
                System.out.println("Closed connection with client: " + socket.getInetAddress().getHostAddress());
            } catch (Exception e) {
                // Handles any exceptions that occur while closing the socket
                System.out.println("Error closing socket for client: " + socket.getInetAddress().getHostAddress());
                e.printStackTrace();
            }
        }
    }
}
