package state;

import composite.AtomExpr;

// State for when the user has just entered an add/sub operator and is waiting to enter the right operand
public class WaitingForAddSubOperandState implements CalculatorState {

    @Override
    public void handleDigit(CalculatorContext context, String digit) {
        // Start accumulating the right operand for the current AddSubExpr
        context.setCurrentDigits(digit);
        AtomExpr atom = context.buildCurrentAtom();
        context.getCurrentAddSubExpr().addRight(atom);
        // Transition to getting add/sub operand state to allow chaining
        context.setState(new GettingAddSubOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleAddSub(CalculatorContext context, String op) {
        // Nothing to handle in this state, must wait for operand first
    }

    @Override
    public void handleMulDiv(CalculatorContext context, String op) {
        // Nothing to handle in this state, must wait for operand first
    }

    @Override
    public void handleEquals(CalculatorContext context) {
        // Nothing to handle in this state, must wait for operand first
    }

    @Override
    public void handleClear(CalculatorContext context) {
        // Clear everything and go back to start state
        context.reset();
    }
}
