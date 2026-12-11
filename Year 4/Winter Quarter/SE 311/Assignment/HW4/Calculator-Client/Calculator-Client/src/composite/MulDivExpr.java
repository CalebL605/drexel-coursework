package composite;

import visitor.ExpressionVisitor;

// Represents a multiplication or division expression in the expression tree
public class MulDivExpr extends Expression {
    // Attributes
    private Expression left;    // Left child expression
    private Expression right;   // Right child expression
    private char operator;      // Operator: '*' for multiplication, '/' for division

    // Constructor
    public MulDivExpr(char operator) {
        this.operator = operator;
        this.left = null;
        this.right = null;
    }

    // Add expression to the left of the current node
    @Override
    public void addLeft(Expression expr) {
        this.left = expr;
    }

    // Add expression to the right of the current node
    @Override
    public void addRight(Expression expr) {
        this.right = expr;
    }

    // Get the left child expression
    @Override
    public Expression getLeft() {
        return left;
    }

    // Get the right child expression
    @Override
    public Expression getRight() {
        return right;
    }

    // Get the operator of the expression
    @Override
    public char getOperator() {
        return operator;
    }

    // Accept method for the visitor pattern
    @Override
    public Object accept(ExpressionVisitor visitor) {
        return visitor.visitMulDiv(this);
    }
}