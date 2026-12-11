package Controller;

import Input.*;
import Output.*;
import Alphabetizer.*;

import java.util.List;
import java.util.ArrayList;

public class SystemFactory {
    // Attributes
    private SystemConfig config;

    // Constructor
    public SystemFactory(String configFilePath) {
        this.config = new SystemConfig(configFilePath);
    }

    // ================================== Methods ================================== //
    
    // Creates and returns an InputReader based on configuration
    public InputReader createInputReader() {
        switch (config.getInputType()) {
            // Future input types can be added here
            case "text":
            default:
                return new TextInputReader();
        }
    }

    // Creates and returns an OutputWriter based on configuration
    public OutputWriter createOutputWriter() {
        switch (config.getOutputType()) {
            // Future output types can be added here
            case "console":
            default:
                return new ConsoleOutputWriter();
        }
    }

    // Creates and returns an Alphabetizer based on configuration
    public Alphabetizer createAlphabetizer() {
        switch (config.getAlphabetizerOrder()) {
            // Future alphabetizer orders can be added here
            case "ascending":
            default:
                return new AscendingAlphabetizer(config.isAlphabetizerIgnoreCase());
        }
    }

    // Returns stop words list from configuration
    public List<String> getStopWords() {
        List<String> stopWords = new ArrayList<String>();

        // Check if filtering is enabled
        if (config.isIndexFilterEnabled()) {
            // Retrieve stop words from configuration
            String stopWordsStr = config.getStopWords();
            // Check if stop words string is not empty
            if (!stopWordsStr.isEmpty()) {
                // Split the string into individual words and add to the list
                String[] words = stopWordsStr.split(",");
                for (String word : words) {
                    stopWords.add(word.trim());
                }
            }
        }

        return stopWords;
    }
}
