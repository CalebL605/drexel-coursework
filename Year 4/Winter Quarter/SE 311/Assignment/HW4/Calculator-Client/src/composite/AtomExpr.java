package composite;

import visitor.ExpressionVisitor;

// Represents an atomic expression (a number) in the expression tree
public class AtomExpr extends Expression {
    // The value of the atomic expression
    private double value;

    // Constructor
    public AtomExpr(double value) {
        this.value = value;
    }

    // Gets the value of the atomic expression
    public double getValue() {
        return value;
    }

    // Sets the value of the atomic expression
    public void setValue(double value) {
        this.value = value;
    }

    // Accept method for the visitor pattern
    @Override
    public Object accept(ExpressionVisitor visitor) {
        return visitor.visitAtom(this);
    }
}

