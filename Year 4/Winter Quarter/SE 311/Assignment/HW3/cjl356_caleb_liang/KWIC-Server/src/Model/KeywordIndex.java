package Model;

import java.util.List;

public class KeywordIndex {
    // Attributes
    private String keyword;
    private List<Integer> lineNumbers;

    // Constructor
    public KeywordIndex(String keyword, List<Integer> lineNumbers) {
        this.keyword = keyword;
        this.lineNumbers = lineNumbers;
    }

    // ========================= Methods ========================= //

    // String representation
    @Override
    public String toString() {
        // Convert line numbers to a comma-separated string
        StringBuilder lineNumbersStr = new StringBuilder();
        // Append each line number
        for (int i = 0; i < lineNumbers.size(); i++) {
            lineNumbersStr.append(lineNumbers.get(i));
            // Add a comma if not the last line number
            if (i < lineNumbers.size() - 1) {
                lineNumbersStr.append(", ");
            }
        }
        // Return the formatted string
        return keyword + " | " + lineNumbersStr.toString();
    }

    // Getters
    public String getKeyword() {
        return keyword;
    }

    public List<Integer> getLineNumbers() {
        return lineNumbers;
    }

    // Method to add a line number to the index
    public void addLineNumber(int lineNumber) {
        if (!lineNumbers.contains(lineNumber)) {
            lineNumbers.add(lineNumber);
        }
    }
}