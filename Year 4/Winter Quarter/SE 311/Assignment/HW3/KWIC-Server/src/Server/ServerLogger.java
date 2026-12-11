package Server;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ServerLogger {
    // Attributes
    private final String logFilePath;
    private int totalRequests;
    private int successfulRequests;

    // Constructor
    public ServerLogger(String logFilePath) {
        this.logFilePath = logFilePath;
        this.totalRequests = 0;
        this.successfulRequests = 0;
    }

    // =========================================== Methods =========================================== //

    // Method to log a client request and whether it was successful
    public synchronized void logRequest(boolean successful) {
        // Increment the total request count
        totalRequests++;
        // Increment the successful request count if the search was successful
        if (successful) {
            successfulRequests++;
        }
        // Write the updated log to the log file
        writeLog();
    }

    // Helper method to write the log information to the log file
    private void writeLog() {
        // Set up a writer to write to the log file, overwriting the existing content
        try (PrintWriter writer = new PrintWriter(new FileWriter(logFilePath, false))) {
            // Log the total number of search requests and the number of successful search requests
            writer.println("Total search requests: " + totalRequests);
            writer.println("Successful search requests: " + successfulRequests);
        } catch (IOException e) {
            // Handle any exceptions that occur while writing to the log file
            System.out.println("Error: Unable to write to log file.");
            e.printStackTrace();
        }
    }
}
