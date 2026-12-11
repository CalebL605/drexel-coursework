package state;

// Interface for the state of the calculator
public interface CalculatorState {
    // Method to handle digit input
    void handleDigit(CalculatorContext context, String digit);
    // Method to handle addition and subtraction operations
    void handleAddSub(CalculatorContext context, String op);
    // Method to handle multiplication and division operations  
    void handleMulDiv(CalculatorContext context, String op);
    // Method to handle the equals operation
    void handleEquals(CalculatorContext context);
    // Method to handle the clear operation
    void handleClear(CalculatorContext context);
}