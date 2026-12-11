package observer;

// Subject interface for the calculator model
public interface CalculatorSubject {
    // Add observer to the list of observers
    void addObserver(CalculatorObserver observer);
    // Remove observer from the list of observers
    void removeObserver(CalculatorObserver observer);
    // Notify all observers of a change in the button input
    void notifyObservers(String input);
}
