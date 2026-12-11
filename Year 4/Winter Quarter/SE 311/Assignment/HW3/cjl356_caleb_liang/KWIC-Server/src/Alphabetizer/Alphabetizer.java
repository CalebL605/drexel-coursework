package Alphabetizer;

import Model.Line;
import Model.KeywordIndex;

import java.util.List;

// Interface for alphabetizing lines of text in different orders
public interface Alphabetizer {
    // Method to alphabetize a list of lines
    List<Line> alphabetizeLines(List<Line> lines);

    // Method to alphabetize a list of keyword indices
    List<KeywordIndex> alphabetizeIndices(List<KeywordIndex> indices);
}
