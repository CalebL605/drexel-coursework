package state;

import composite.*;

// State for when the user is entering the first operand of the expression
public class GettingFirstOperandState implements CalculatorState {

    @Override
    public void handleDigit(CalculatorContext context, String digit) {
        // Append digit to current number (multi-digit support)
        context.appendDigit(digit);
        AtomExpr atom = context.buildCurrentAtom();
        context.setRoot(atom);
        // Stay in same state
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleAddSub(CalculatorContext context, String op) {
        // Create AddSubExpr, set left to current root
        AddSubExpr addSubExpr = new AddSubExpr(op.charAt(0));
        addSubExpr.addLeft(context.getRoot());
        context.setRoot(addSubExpr);
        context.setCurrentAddSubExpr(addSubExpr);
        context.setCurrentMulDivExpr(null);
        context.setCurrentDigits("");
        // Transition to waiting for add/sub operand state
        context.setState(new WaitingForAddSubOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleMulDiv(CalculatorContext context, String op) {
        // Create MulDivExpr, set left to current root
        MulDivExpr mulDivExpr = new MulDivExpr(op.charAt(0));
        mulDivExpr.addLeft(context.getRoot());
        context.setRoot(mulDivExpr);
        context.setCurrentMulDivExpr(mulDivExpr);
        context.setCurrentAddSubExpr(null);
        context.setCurrentDigits("");
        // Transition to waiting for mul/div operand state
        context.setState(new WaitingForMulDivOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleEquals(CalculatorContext context) {
        // Single number, evaluate it and send to server
        double result = context.evaluateTree();
        String resultStr = CalculatorContext.formatResult(result);
        String exprStr = context.printTree();
        String equation = exprStr + "=" + resultStr;
        context.updateDisplay(resultStr);
        context.sendToServer(equation);
        context.setRoot(null);
        context.setCurrentAddSubExpr(null);
        context.setCurrentMulDivExpr(null);
        context.setCurrentDigits("");
        // Transition to result state to wait for next input
        context.setState(new ResultState());
    }

    @Override
    public void handleClear(CalculatorContext context) {
        // Clear everything and go back to start state
        context.reset();
    }
}
