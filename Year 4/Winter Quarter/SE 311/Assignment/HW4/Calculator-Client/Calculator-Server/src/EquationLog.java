import java.util.ArrayList;
import java.util.List;

public class EquationLog {
    // Attributes
    private List<String> equations; // List to store the equations received from clients
    private int equationCount;      // Counter to keep track of the total number of equations received

    // Constructor
    public EquationLog() {
        equations = new ArrayList<>();
        equationCount = 0;
    }

    // Method to add a new equation to the log and update the count
    public synchronized void addEquation(String equation) {
        equations.add(equation);
        equationCount++;
        displayStatus();
    }

    // Method to display the current status of the equation log
    public synchronized void displayStatus() {
        System.out.println("========================================");
        System.out.println("Total successful calculations: " + equationCount);
        System.out.println("Equations list:");
        for (int i = 0; i < equations.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + equations.get(i));
        }
        System.out.println("========================================");
    }
}