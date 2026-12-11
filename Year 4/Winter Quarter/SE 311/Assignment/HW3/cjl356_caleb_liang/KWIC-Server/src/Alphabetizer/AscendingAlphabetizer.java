package Alphabetizer;

import Model.Line;
import Model.KeywordIndex;

import java.util.List;

// Implementation of Alphabetizer that sorts lines in ascending order
public class AscendingAlphabetizer implements Alphabetizer {
    // Attributes
    private boolean ignoreCase;

    // Constructor with custom ignoreCase parameter
    public AscendingAlphabetizer(boolean ignoreCase) {
        this.ignoreCase = ignoreCase;
    }

    // ===================================== Methods ===================================== // 

    // Method to alphabetize lines in ascending order
    @Override
    public List<Line> alphabetizeLines(List<Line> lines) {
        // Sort lines based on the ignoreCase flag
        if (ignoreCase) {
            lines.sort((l1, l2) -> l1.getLineContent().compareToIgnoreCase(l2.getLineContent()));
        } 
        else {
            lines.sort((l1, l2) -> l1.getLineContent().compareTo(l2.getLineContent()));
        }
        return lines;
    }

    // Method to alphabetize keyword indices in ascending order
    @Override
    public List<KeywordIndex> alphabetizeIndices(List<KeywordIndex> indices) {
        // Sort keyword indices based on the ignoreCase flag
        if (ignoreCase) {
            indices.sort((i1, i2) -> i1.getKeyword().compareToIgnoreCase(i2.getKeyword()));
        } 
        else {
            indices.sort((i1, i2) -> i1.getKeyword().compareTo(i2.getKeyword()));
        }
        return indices;
    }
}
