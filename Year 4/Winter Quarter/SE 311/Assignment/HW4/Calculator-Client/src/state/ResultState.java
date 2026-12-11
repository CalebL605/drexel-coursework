package state;

import composite.AtomExpr;

// State for when the user has just calculated a result
public class ResultState implements CalculatorState {

    @Override
    public void handleDigit(CalculatorContext context, String digit) {
        // Start a new calculation
        context.setCurrentDigits(digit);
        AtomExpr atom = context.buildCurrentAtom();
        context.setRoot(atom);
        context.setCurrentAddSubExpr(null);
        context.setCurrentMulDivExpr(null);
        // Transition to getting first operand state
        context.setState(new GettingFirstOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleAddSub(CalculatorContext context, String op) {
        // Clear everything and go back to start state
        context.reset();
    }

    @Override
    public void handleMulDiv(CalculatorContext context, String op) {
        // Clear everything and go back to start state
        context.reset();
    }

    @Override
    public void handleEquals(CalculatorContext context) {
        // Clear everything and go back to start state
        context.reset();
    }

    @Override
    public void handleClear(CalculatorContext context) {
        // Clear everything and go back to start state
        context.reset();
    }
}
