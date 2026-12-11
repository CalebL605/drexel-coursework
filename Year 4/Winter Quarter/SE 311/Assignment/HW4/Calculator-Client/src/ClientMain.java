import javax.swing.SwingUtilities;

import gui.CalculatorView;
import network.ServerConnection;
import state.CalculatorContext;

public class ClientMain {
    // Main method to start the client application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create the calculator client GUI
            CalculatorView clientView = new CalculatorView();

            // Attempt to connect to the server
            ServerConnection serverConnection = null;
            try {
                serverConnection = new ServerConnection("localhost", 8080);
                System.out.println("Connected to server.");
            } catch (Exception e) {
                System.out.println("Warning: Could not connect to server. " + e.getMessage());
            }

            // Create the calculator context and link it to the view and server connection
            CalculatorContext context = new CalculatorContext(clientView.getDisplayPanel(), serverConnection);
            clientView.addObserver(context);
            clientView.setVisible(true);
        });
    }
}
