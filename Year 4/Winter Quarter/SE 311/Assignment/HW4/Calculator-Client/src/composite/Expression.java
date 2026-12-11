package composite;

import visitor.ExpressionVisitor;

public abstract class Expression {
    // Accept method for the visitor pattern
    public abstract Object accept(ExpressionVisitor visitor);

    // Add expression to the left of the current node
    public void addLeft(Expression expr) {
        throw new UnsupportedOperationException("Leaf node does not support addLeft");
    }

    // Add expression to the right of the current node
    public void addRight(Expression expr) {
        throw new UnsupportedOperationException("Leaf node does not support addRight");
    }

    // Get the left child expression
    public Expression getLeft() {
        throw new UnsupportedOperationException("Leaf node does not support getLeft");
    }

    // Get the right child expression
    public Expression getRight() {
        throw new UnsupportedOperationException("Leaf node does not support getRight");
    }

    // Get the operator of the expression
    public char getOperator() {
        throw new UnsupportedOperationException("Leaf node does not support getOperator");
    }
}