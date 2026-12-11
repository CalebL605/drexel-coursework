package Function;

import Alphabetizer.Alphabetizer;
import Model.KeywordIndex;

import java.util.List;
import java.util.ArrayList;

public class IndexGeneration {
    // Attributes
    private Alphabetizer alphabetizer;

    // Constructor
    public IndexGeneration(Alphabetizer alphabetizer) {
        this.alphabetizer = alphabetizer;
    }

    // ======================================== Methods ======================================== //

    // Main method to perform index generation on the input
    public List<KeywordIndex> runIndexGeneration(List<String> lines) {
        // Initialize list to hold keyword indices
        List<KeywordIndex> keywordIndices = new ArrayList<KeywordIndex>();
        // Generate keyword indices for each line
        for (int i = 0; i < lines.size(); i++) {
            // Split the line into words
            String[] words = lines.get(i).split("\\s+");
            // Turn each word into a keyword index
            generateKeywords(keywordIndices, words, i + 1);   
        }
        // Alphabetize the keyword indices
        keywordIndices = alphabetizer.alphabetizeIndices(keywordIndices);
        // Return the list of keyword indices
        return keywordIndices;
    }

    // Helper method to transform words into keyword indices
    private void generateKeywords(List<KeywordIndex> keywordIndices, String[] words, int lineNumber) {
        for (String word : words) {
            // Check if the word is already in the indices
            if (keywordIndices.stream().noneMatch(k -> k.getKeyword().equals(word))) {
                // If not, create a new keyword index
                List<Integer> lineNumbers = new ArrayList<>();
                lineNumbers.add(lineNumber);
                keywordIndices.add(new KeywordIndex(word, lineNumbers));
            } else {
                // If it exists, add the line number to the existing keyword index
                for (KeywordIndex k : keywordIndices) {
                    if (k.getKeyword().equals(word)) {
                        k.addLineNumber(lineNumber);
                        break;
                    }
                }
            }
        }
    }
}
