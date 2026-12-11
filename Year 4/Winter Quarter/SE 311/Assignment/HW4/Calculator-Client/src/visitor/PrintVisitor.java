package visitor;

import composite.*;

// Visitor implementation to print the expression tree as a string
public class PrintVisitor implements ExpressionVisitor {
    // Visitor method to print an Atom expression
    @Override
    public Object visitAtom(AtomExpr expr) {
        // Get the value of the atom expression
        double val = expr.getValue();
        // If the value is an integer, print it without decimal point
        if (val == (long) val) {
            return String.valueOf((long) val);
        }
        // Else, print the value as a double
        return String.valueOf(val);
    }

    // Visitor method to print an Add/Sub expression
    @Override
    public Object visitAddSub(AddSubExpr expr) {
        // Get the left sub-expression as a string
        String left = (String) expr.getLeft().accept(this);
        // Get the operator as a string
        String op = String.valueOf(expr.getOperator());
        // Check if there is a right sub-expression
        if (expr.getRight() != null) {
            // Get the right sub-expression as a string
            String right = (String) expr.getRight().accept(this);
            // Combine the left, operator, and right into a single string
            return left + op + right;
        } else {
            // Just return the left and operator as a string
            return left + op;
        }
    }

    // Visitor method to print a Mul/Div expression
    @Override
    public Object visitMulDiv(MulDivExpr expr) {
        // Get the left sub-expression as a string
        String left = (String) expr.getLeft().accept(this);
        // Get the operator as a string
        String op = String.valueOf(expr.getOperator());
        // Check if there is a right sub-expression
        if (expr.getRight() != null) {
            // Get the right sub-expression as a string
            String right = (String) expr.getRight().accept(this);
            // Combine the left, operator, and right into a single string
            return left + op + right;
        } else {
            // Just return the left and operator as a string
            return left + op;
        }
    }
}

