package Function;

import Model.KeywordIndex;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

public class IndexFilter {
    // Filter keyword indices by removing trivial words
    public static List<KeywordIndex> filterTrivialWords(List<KeywordIndex> indices, Set<String> trivialWords) {
        // List to hold filtered keyword indices
        List<KeywordIndex> filtered = new ArrayList<>();

        // Iterate through each keyword index
        for (KeywordIndex ki : indices) {
            // If the keyword is not in the set of trivial words, add it to the filtered list
            if (!trivialWords.contains(ki.getKeyword().toLowerCase())) {
                filtered.add(ki);
            }
        }
        
        // Return the filtered Keyword Index list
        return filtered;
    }
}