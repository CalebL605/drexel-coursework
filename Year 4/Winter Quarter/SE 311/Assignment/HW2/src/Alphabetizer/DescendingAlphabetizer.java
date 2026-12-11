package Alphabetizer;

import Model.Line;
import Model.KeywordIndex;

import java.util.List;

// Implementation of Alphabetizer that sorts lines in descending order
public class DescendingAlphabetizer implements Alphabetizer {
    // Attributes
    private boolean ignoreCase;

    // Constructor with custom ignoreCase parameter
    public DescendingAlphabetizer(boolean ignoreCase) {
        this.ignoreCase = ignoreCase;
    }

    // ===================================== Methods ===================================== // 

    // Method to alphabetize lines in descending order
    @Override
    public List<Line> alphabetizeLines(List<Line> lines) {
        // Sort lines in descending order based on the ignoreCase flag
        if (ignoreCase) {
            lines.sort((l1, l2) -> l2.getLineContent().compareToIgnoreCase(l1.getLineContent()));
        } 
        else {
            lines.sort((l1, l2) -> l2.getLineContent().compareTo(l1.getLineContent()));
        }
        return lines;
    }

    // Method to alphabetize keyword indices in descending order
    @Override
    public List<KeywordIndex> alphabetizeIndices(List<KeywordIndex> indices) {
        // Sort keyword indices in descending order based on the ignoreCase flag
        if (ignoreCase) {
            indices.sort((i1, i2) -> i2.getKeyword().compareToIgnoreCase(i1.getKeyword()));
        } 
        else {
            indices.sort((i1, i2) -> i2.getKeyword().compareTo(i1.getKeyword()));
        }
        return indices;
    }
}
