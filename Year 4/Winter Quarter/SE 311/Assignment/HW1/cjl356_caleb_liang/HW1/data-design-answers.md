# Data Design

## 1. What data structure did you use to store the lines read from the input file?

**Data Structure Used:**  `List<String>`

**Explanation:**  
The lines read from the input file are stored in a `List<String>`, where each element represents one original sentence from the file. The position of each element in the list corresponds to the original line number (index + 1). There was no need for a more complex structure since the lines are simply stored as strings without additional attributes at this stage.

## 2. What data structure did you use to store the circularly shifted lines (or their indexes)?

**Data Structure Used:**  `List<Line>`

**Explanation:**  
The circularly shifted lines are stored in a `List<Line>`, where each `Line` object contains two attributes: the shifted text and the original line number. This structure allows for easy sorting and retrieval of both the shifted content and its source line.

## 3. What data structure did you use to store the sorted lines (or their indexes)?

**Data Structure Used:**  `List<Line>`

**Explanation:**  
Sorted circularly shifted lines are stored in the same `List<Line>` structure after being processed by an `Alphabetizer` strategy. The list is sorted in place based on configurable alphabetizing policies such as ascending or descending order and case sensitivity. By using the same structure, we maintain consistency and facilitate easy access to both the shifted text and original line numbers.
