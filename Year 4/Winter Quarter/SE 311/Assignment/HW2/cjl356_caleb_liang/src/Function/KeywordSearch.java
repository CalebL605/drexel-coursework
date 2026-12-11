package Function;

import Model.Line;

import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class KeywordSearch {
    // Main method to perform keyword search on the input lines
    public static List<Line> runKeywordSearch(List<String> lines, String keyword) {
        // Initialize list to hold lines containing the keyword
        List<Line> keywordLines = new ArrayList<Line>();
        // Initialize pattern for case-insensitive search
        Pattern pattern = Pattern.compile(Pattern.quote(keyword), Pattern.CASE_INSENSITIVE);

        // Search each line for the keyword
        for (int i = 0; i < lines.size(); i++) {
            // Create a matcher for the current line
            Matcher matcher = pattern.matcher(lines.get(i));
            // If the keyword is found, highlight it and add to the list
            if (matcher.find()) {
                String highlightedLine = matcher.replaceAll("**$0**");
                keywordLines.add(new Line(highlightedLine, i + 1));
            }
        }
        
        // Return the list of lines containing the keyword
        return keywordLines;
    }
}
