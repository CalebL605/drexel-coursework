package network;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class ServerConnection {
    // Attributes
    private Socket socket;      // Socket for communication with the server
    private PrintWriter out;    // PrintWriter to send data to the server

    // Constructor
    public ServerConnection(String host, int port) throws IOException {
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    // Method to send an equation to the server
    public void sendEquation(String equation) {
        if (out != null) {
            out.println(equation);
            out.flush();
        }
    }

    // Method to close the connection to the server
    public void close() {
        try {
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
