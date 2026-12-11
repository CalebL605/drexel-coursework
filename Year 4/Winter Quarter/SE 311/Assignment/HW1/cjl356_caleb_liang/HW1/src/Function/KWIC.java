package Function;

import Alphabetizer.Alphabetizer;
import Model.Line;

import java.util.List;
import java.util.ArrayList;

public class KWIC {
    // Attributes
    private Alphabetizer alphabetizer;

    // Constructor
    public KWIC(Alphabetizer alphabetizer) {
        this.alphabetizer = alphabetizer;
    }

    // ======================================== Methods ======================================== //

    // Main method to perform KWIC processing on the input
    public List<Line> runKWIC(List<String> lines) {
        // Initialize list to hold shifted lines
        List<Line> shiftedLines = new ArrayList<Line>();
        // Generate circular shifts for each line
        for (int i = 0; i < lines.size(); i++) {
            generateShifts(shiftedLines, lines.get(i), i + 1);
        }
        // Alphabetize the shifted lines
        shiftedLines = alphabetizer.alphabetizeLines(shiftedLines);
        // Return the list of shifted and alphabetized lines
        return shiftedLines;
    }

    // Helper method to generate circular shifts for a given line
    private void generateShifts(List<Line> shiftedLines, String line, int lineNumber) {
        // Split the line into words
        String[] words = line.split("\\s+");
        // Generate all circular shifts for the line
        for (int i = 0; i < words.length; i++) {
            StringBuilder shiftedLine = new StringBuilder();
            // Create a circular shift by rotating the words
            for (int j = 0; j < words.length; j++) {
                shiftedLine.append(words[(i + j) % words.length]).append(" ");
            }
            // Add the shifted line to the list with its original line number
            shiftedLines.add(new Line(shiftedLine.toString().trim(), lineNumber));
        }
    }
}
