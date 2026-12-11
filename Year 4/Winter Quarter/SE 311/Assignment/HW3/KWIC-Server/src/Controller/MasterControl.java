package Controller;

import Input.InputReader;
import Output.OutputWriter;
import Alphabetizer.Alphabetizer;
import Function.*;
import Model.*;

import java.io.File;
import java.util.List;
import java.util.Set;

public class MasterControl {
    // Attributes
    private List<String> lines;
    private OutputWriter outputWriter;
    private Alphabetizer alphabetizer;
    private Set<String> trivialWords;
    private boolean initialized = false;
    
    //Constructor
    public MasterControl(String configPath) {
        // Read user options from config file
        OptionReader.readOptions(configPath);

        // Validate user options
        if (!OptionReader.validateOptions()) {
            return;
        }

        // Get the directory of the config file
        String configDir = new File(configPath).getParent();
        if (configDir == null || configDir.isEmpty()) {
            configDir = ".";
        }

        // Initialize InputReader
        InputReader inputReader = (InputReader) OptionReader.getObjectFromKey("Input");

        // Read input lines from the input file
        String inputFilePath = OptionReader.getString("InputFileName");
        this.lines = inputReader.readInput(inputFilePath);

        // Build the output file paths
        String outputFileName = OptionReader.getString("OutputFileName");
        String outputFilePath = configDir + File.separator + "outputs" + File.separator + outputFileName;

        // Initialize OutputWriter
        String outputSelection = OptionReader.getString("Output");
        if (outputSelection.equals("TxtOutputObj")) {
            this.outputWriter = (OutputWriter) OptionReader.getObjectFromKey(
                    "Output", 
                    new Class<?>[]{String.class},
                    new Object[]{outputFilePath}
            );
        } else {
            this.outputWriter = (OutputWriter) OptionReader.getObjectFromKey("Output");
        }

        // Initialize Alphabetizer
        this.alphabetizer = (Alphabetizer) OptionReader.getObjectFromKey(
                "Order",
                new Class<?>[]{boolean.class},
                new Object[]{OptionReader.getBoolean("IgnoreCase")}
        );

        // Load index filter settings
        if (OptionReader.getBoolean("WordFiltering")) {
            this.trivialWords = OptionReader.getTrivialWords("TrivialWords");
        } else {
            this.trivialWords = null;
        }

        // Mark as initialized
        this.initialized = true;
    }

    // ========================================== Methods ========================================== //

    // Method to check if MasterControl is properly initialized
    public boolean isInitialized() {
        return initialized;
    }

    // Method to check if there are input lines to process
    private boolean hasInput() {
        // Check if lines are null or empty
        if (lines == null || lines.isEmpty()) {
            System.out.println("No input lines to process. Exiting...");
            return false;
        }
        return true;
    }

    // Method to process KWIC
    public void processKwic() {
        if (hasInput()) {
            List<Line> shiftedLines = CircularShift.runCircularShift(lines, alphabetizer);
            outputWriter.writeCircularShiftOutput(shiftedLines);
        }
    }

    // Method to process Keyword Search
    public void processKeywordSearch(String keyword) {
        if (hasInput()) {
            List<Line> keywordLines = KeywordSearch.runKeywordSearch(lines, keyword);
            outputWriter.writeKeywordSearchOutput(keywordLines, keyword);
        }
    }

    // Overloaded Method to process Keyword Search for client-server communication
    public void processKeywordSearch(String keyword, OutputWriter socketOutputWriter) {
        if (hasInput()) {
            List<Line> keywordLines = KeywordSearch.runKeywordSearch(lines, keyword);
            socketOutputWriter.writeKeywordSearchOutput(keywordLines, keyword);
        }
    }

    // Method to process Index Generation
    public void processIndexGeneration() {
        if (hasInput()) {
            List<KeywordIndex> indices = IndexGeneration.runIndexGeneration(lines, alphabetizer);
            // Filter trivial words if enabled and not empty
            if (trivialWords != null && !trivialWords.isEmpty()) {
                indices = IndexFilter.filterTrivialWords(indices, trivialWords);
            }
            outputWriter.writeIndexGenerationOutput(indices);
        }
    }
}