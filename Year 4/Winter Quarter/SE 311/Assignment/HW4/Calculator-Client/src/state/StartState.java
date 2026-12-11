package state;

import composite.AtomExpr;

// Initial state of the calculator, waiting for the first digit input
public class StartState implements CalculatorState {

    @Override
    public void handleDigit(CalculatorContext context, String digit) {
        // First digit typed: start accumulating, create AtomExpr as root
        context.setCurrentDigits(digit);
        AtomExpr atom = context.buildCurrentAtom();
        context.setRoot(atom);
        context.setState(new GettingFirstOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleAddSub(CalculatorContext context, String op) {
        // Nothing to handle in StartState
    }

    @Override
    public void handleMulDiv(CalculatorContext context, String op) {
        // Nothing to handle in StartState
    }

    @Override
    public void handleEquals(CalculatorContext context) {
        // Nothing to handle in StartState
    }

    @Override
    public void handleClear(CalculatorContext context) {
        // Clear has no effect in StartState, remain unchanged
        context.reset();
    }
}

