import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class KWICClient {
    // Attributes
    private static final String SERVER_ADDR = "localhost";
    private static final int SERVER_PORT = 8080;
    private static final int TIMEOUT = 30000; // Timeout in milliseconds

    // Main method to start the client
    public static void main(String[] args) {
        // Create a Scanner to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // Create a socket to connect to the server
        Socket socket = null;
        try {
            socket = new Socket(SERVER_ADDR, SERVER_PORT);
            socket.setSoTimeout(TIMEOUT);

            // Get I/O streams from the socket
            PrintStream out = new PrintStream(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Prompt the user to enter a keyword to search for
            System.out.print("Enter a keyword to search for: ");
            String keyword = scanner.nextLine().trim();

            // Validate the user input
            if (keyword.isEmpty()) {
                System.out.println("Error: No keyword entered.");
                scanner.close();
                return;
            }

            // Send the keyword search request to the server
            out.println(keyword);

            // Read the response from the server and print it to the console
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }
        } catch (SocketTimeoutException e) {
            // Handle socket exceptions, such as timeouts or connection issues
            System.out.println("Error: The KWIC server is not responding.");
            e.printStackTrace();
        } catch (Exception e) {
            // Handle any other exceptions that may occur during communication with the server
            System.out.println("Error: An unexpected error occurred while communicating with the KWIC server.");
            e.printStackTrace();
        } finally {
            // Ensure the socket is closed when done to free up resources
            if (socket != null) {
                try {
                    socket.close();
                } catch (Exception e) {
                    System.out.println("Error closing socket.");
                    e.printStackTrace();
                }
            }
            // Close the scanner used for user input
            scanner.close();
        }
        
    }
}
