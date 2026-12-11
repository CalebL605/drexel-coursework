package state;

import observer.CalculatorObserver;
import composite.*;
import gui.DisplayPanel;
import network.ServerConnection;
import visitor.EvaluateVisitor;
import visitor.PrintVisitor;

// Context class for the calculator, implementing the observer pattern to receive updates from the view
public class CalculatorContext implements CalculatorObserver {
    // Attributes
    private CalculatorState currentState;       // Current state of the calculator
    private Expression root;                    // Root of the expression tree
    private AddSubExpr currentAddSubExpr;       // Current addition/subtraction expression being built
    private MulDivExpr currentMulDivExpr;       // Current multiplication/division expression being built
    private String currentDigits;               // Accumulated digits for the current number being entered
    private DisplayPanel displayPanel;          // Reference to the display panel for updating the display
    private ServerConnection serverConnection;  // Connection to the server
    private PrintVisitor printVisitor;          // Visitor for printing the expression tree
    private EvaluateVisitor evaluateVisitor;    // Visitor for evaluating the expression tree

    // Constructor
    public CalculatorContext(DisplayPanel displayPanel, ServerConnection serverConnection) {
        this.displayPanel = displayPanel;
        this.serverConnection = serverConnection;
        this.printVisitor = new PrintVisitor();
        this.evaluateVisitor = new EvaluateVisitor();
        reset();
    }

    // Method to handle updates from the view (button presses)
    @Override
    public void update(String input) {
        // Handle input based on the type of button pressed
        if (input.equals("C")) {
            currentState.handleClear(this);
        } else if (input.equals("=")) {
            currentState.handleEquals(this);
        } else if (input.equals("+") || input.equals("-")) {
            currentState.handleAddSub(this, input);
        } else if (input.equals("*") || input.equals("/")) {
            currentState.handleMulDiv(this, input);
        } else {
            currentState.handleDigit(this, input);
        }
    }

    // Get the current state of the calculator
    public CalculatorState getState() {
        return currentState;
    }

    // Update the current state of the calculator
    public void setState(CalculatorState state) {
        this.currentState = state;
    }

    // Get the root of the expression tree
    public Expression getRoot() {
        return root;
    }

    // Set the root of the expression tree
    public void setRoot(Expression root) {
        this.root = root;
    }

    // Get the current addition/subtraction expression being built
    public AddSubExpr getCurrentAddSubExpr() {
        return currentAddSubExpr;
    }

    // Set the current addition/subtraction expression being built
    public void setCurrentAddSubExpr(AddSubExpr expr) {
        this.currentAddSubExpr = expr;
    }

    // Get the current multiplication/division expression being built
    public MulDivExpr getCurrentMulDivExpr() {
        return currentMulDivExpr;
    }

    // Set the current multiplication/division expression being built
    public void setCurrentMulDivExpr(MulDivExpr expr) {
        this.currentMulDivExpr = expr;
    }

    // Get the current digits being entered
    public String getCurrentDigits() {
        return currentDigits;
    }

    // Set the current digits being entered
    public void setCurrentDigits(String digits) {
        this.currentDigits = digits;
    }

    // Append a digit to the current digits being entered
    public void appendDigit(String digit) {
        this.currentDigits += digit;
    }

    // Build an AtomExpr from the current digits being entered
    public AtomExpr buildCurrentAtom() {
        double value = Double.parseDouble(currentDigits);
        return new AtomExpr(value);
    }

    // Use PrintVisitor to get the string representation of the current expression tree
    public String printTree() {
        // If there is no expression tree, just return the current digits
        if (root == null) {
            return currentDigits;
        }
        // Otherwise, use the PrintVisitor to get the string representation of the tree
        String result = (String) root.accept(printVisitor);
        return result;
    }

    // Use EvaluateVisitor to evaluate the current expression tree and return the result
    public double evaluateTree() {
        return (Double) root.accept(evaluateVisitor);
    }

    // Update the display with the current expression tree
    public void updateDisplay() {
        String treeStr = printTree();
        displayPanel.setDisplayText(treeStr);
    }

    // Update the display with a specific text (used for showing result)
    public void updateDisplay(String text) {
        displayPanel.setDisplayText(text);
    }

    // Send the evaluated result to the server
    public void sendToServer(String equation) {
        if (serverConnection != null) {
            serverConnection.sendEquation(equation);
        }
    }

    // Reset the calculator to its initial state
    public void reset() {
        root = null;
        currentAddSubExpr = null;
        currentMulDivExpr = null;
        currentDigits = "";
        currentState = new StartState();
        displayPanel.setDisplayText("0");
    }

    // Format the result to remove unnecessary decimal places
    public static String formatResult(double result) {
        // If the result is an integer, return it without decimal places
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        // Otherwise, return the result as a string with decimal places
        return String.valueOf(result);
    }
}
