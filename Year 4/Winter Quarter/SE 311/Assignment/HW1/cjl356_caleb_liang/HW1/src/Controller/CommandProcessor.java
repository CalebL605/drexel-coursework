package Controller;

import Input.InputReader;
import Output.OutputWriter;
import Alphabetizer.Alphabetizer;
import Function.*;

import java.util.List;
import java.util.Scanner;

public class CommandProcessor {
    // Attributes
    private OutputWriter outputWriter;
    private List<String> lines;
    private KWIC kwic;
    private KeywordSearch keywordSearch;
    private IndexGeneration indexGeneration;

    //Constructor
    public CommandProcessor(InputReader inputReader, OutputWriter outputWriter, Alphabetizer alphabetizer, 
                            String inputFile) {
        this.outputWriter = outputWriter;
        this.lines = inputReader.readInput(inputFile);
        this.kwic = new KWIC(alphabetizer);
        this.keywordSearch = new KeywordSearch();
        this.indexGeneration = new IndexGeneration(alphabetizer);
    }

    // ============================================== Methods ============================================== //

    // Main method to process commands
    public void processCommands() {
        // Validate input lines
        if (lines == null || lines.isEmpty()) {
            System.out.println("No input lines to process. Exiting...");
            return;
        }

        // Initialize scanner for user input
        Scanner scanner = new Scanner(System.in);

        // System startup message
        System.out.println("\nKWIC system initialized and configured. Ready to process commands.");

        try { 
            // Read input lines from the specified file
            while (true) {
                // Get user command
                System.out.print("> ");
                String command = scanner.nextLine().trim();

                // Process user command
                if (command.equals("kwic")) {
                    // Run KWIC processing
                    outputWriter.writeKWICOutput(kwic.runKWIC(lines));
                }
                else if (command.equals("search")) {
                    // Handle missing keyword error
                    System.out.println("Error: No keyword provided for search command.");
                    continue;
                }
                else if (command.startsWith("search ")) {
                    // Extract keyword
                    String keyword = command.substring(7).trim();
                    // Run keyword search
                    outputWriter.writeKeywordSearchOutput(keywordSearch.runKeywordSearch(lines, keyword), keyword);
                }
                else if (command.equals("index")) {
                    // Run index generation
                    outputWriter.writeIndexGenerationOutput(indexGeneration.runIndexGeneration(lines));
                }
                else if (command.equals("help")) {
                    // Print help message
                    printHelp();
                }
                else if (command.equals("exit")) {
                    // Exit the system
                    System.out.println("KWIC system stopped. Exiting...");
                    break;
                }
                else {
                    // Invalid command handling
                    System.out.println("Error: Invalid command. Run \'help\' to see available commands.");
                }
            }
        } 
        catch (Exception e) {
            // Handle unexpected exceptions gracefully (e.g., Ctrl+C)
            System.out.println("\nKWIC system interrupted. Exiting...");
        } 
        finally {
            // Close the scanner
            scanner.close();
        }
    }

    // Helper method to print the help message
    private void printHelp() {
        System.out.println("--------------------------------------------------------------");
        System.out.println("Available commands:");
        System.out.println("--------------------------------------------------------------");   
        System.out.println("\'kwic\' - Perform KWIC processing on the input lines");
        System.out.println("\'search <keyword>\' - Search for a keyword in the input lines");
        System.out.println("\'index\' - Generate an index of the input lines");
        System.out.println("\'help\' - Display this help message");
        System.out.println("\'exit\' - Exit the KWIC system\n");
    }
}