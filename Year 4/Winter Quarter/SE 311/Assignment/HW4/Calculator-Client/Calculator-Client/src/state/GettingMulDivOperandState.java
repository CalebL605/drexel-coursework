package state;

import composite.*;

// State for when the user is entering the right operand of a mul/div expression
public class GettingMulDivOperandState implements CalculatorState {

    @Override
    public void handleDigit(CalculatorContext context, String digit) {
        // Multi-digit: update the current right operand of MulDivExpr
        context.appendDigit(digit);
        AtomExpr atom = context.buildCurrentAtom();
        context.getCurrentMulDivExpr().addRight(atom);
        // Stay in same state
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleAddSub(CalculatorContext context, String op) {
        // Create a new AddSubExpr with the entire current tree as left
        AddSubExpr newAddSub = new AddSubExpr(op.charAt(0));
        newAddSub.addLeft(context.getRoot());
        context.setRoot(newAddSub);
        context.setCurrentAddSubExpr(newAddSub);
        context.setCurrentMulDivExpr(null);
        context.setCurrentDigits("");
        // Transition to waiting for add/sub operand state to allow chaining
        context.setState(new WaitingForAddSubOperandState());
        context.updateDisplay(context.printTree());
    }

    @Override
    public void handleMulDiv(CalculatorContext context, String op) {
        // Create a new MulDivExpr with the current right operand as left
        MulDivExpr newMulDiv = new MulDivExpr(op.charAt(0));
        newMulDiv.addLeft(context.getCurrentMulDivExpr().getRight());
        context.getCurrentMulDivExpr().addRight(newMulDiv);
        context.setCurrentMulDivExpr(newMulDiv);
        context.setCurrentDigits("");
        // Transition to waiting for mul/div operand state to allow chaining
        context.setState(new WaitingForMulDivOperandState());
        context.updateDisplay(context.printTree());

    }

    @Override
    public void handleEquals(CalculatorContext context) {
        // Evaluate the entire expression tree and send result to server
        String exprStr = context.printTree();
        double result = context.evaluateTree();
        String resultStr = CalculatorContext.formatResult(result);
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
