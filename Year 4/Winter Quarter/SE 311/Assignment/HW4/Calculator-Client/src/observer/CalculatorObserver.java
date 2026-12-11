package observer;

// Observer interface for the calculator model
public interface CalculatorObserver {
    // Update method to be called when the button input changes
    void update(String input);
}
