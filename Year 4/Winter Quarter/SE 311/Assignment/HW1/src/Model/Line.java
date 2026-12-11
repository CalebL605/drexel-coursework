package Model;

public class Line {
    // Attributes
    private String lineContent;
    private int lineNumber;

    // Constructor
    public Line(String lineContent, int lineNumber) {
        this.lineContent = lineContent;
        this.lineNumber = lineNumber;
    }

    // ====================== Methods ====================== //

    // String representation
    @Override
    public String toString() {
        return lineContent + " | " + lineNumber;
    }

    // Getters
    public String getLineContent() {
        return lineContent;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}