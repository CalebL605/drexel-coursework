import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientHandler extends Thread {
    // Attributes
    private Socket socket;      // Socket to communicate with the client
    private EquationLog log;    // Reference to the EquationLog to store received equations
    private BufferedReader in;  // BufferedReader to read input from the client

    // Constructor
    public ClientHandler(Socket socket, EquationLog log) {
        this.socket = socket;
        this.log = log;
    }

    // Run method to handle client communication
    @Override
    public void run() {
        try {
            // Initialize the BufferedReader to read input from the client
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String equation;
            // Continuously read equations sent by the client until the connection is closed
            while ((equation = in.readLine()) != null) {
                System.out.println("Received equation: " + equation);
                log.addEquation(equation);
            }
        } catch (IOException e) {
            // Handle any IO exceptions that may occur during communication with the client
            System.out.println("Client disconnected: " + socket.getInetAddress());
        } finally {
            // Clean up resources by closing the BufferedReader and the socket
            try {
                if (in != null) in.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}