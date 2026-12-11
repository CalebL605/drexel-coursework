package visitor;

import composite.*;

// Visitor implementation to evaluate the expression tree
public class EvaluateVisitor implements ExpressionVisitor {
    // Visitor method to evaluate an Atom expression
    @Override
    public Object visitAtom(AtomExpr expr) {
        // Just return the value of the atom expression
        return expr.getValue();
    }

    // Visitor method to evaluate an Add/Sub expression
    @Override
    public Object visitAddSub(AddSubExpr expr) {
        // Evaluate the left and right sub-expressions
        double leftVal = (Double) expr.getLeft().accept(this);
        double rightVal = (Double) expr.getRight().accept(this);
        // Perform the addition or subtraction based on the operator
        if (expr.getOperator() == '+') {
            return leftVal + rightVal;
        } else {
            return leftVal - rightVal;
        }
    }

    // Visitor method to evaluate a Mul/Div expression
    @Override
    public Object visitMulDiv(MulDivExpr expr) {
        // Evaluate the left and right sub-expressions
        double leftVal = (Double) expr.getLeft().accept(this);
        double rightVal = (Double) expr.getRight().accept(this);
        // Perform the multiplication or division based on the operator
        if (expr.getOperator() == '*') {
            return leftVal * rightVal;
        } else {
            return leftVal / rightVal;
        }
    }
}