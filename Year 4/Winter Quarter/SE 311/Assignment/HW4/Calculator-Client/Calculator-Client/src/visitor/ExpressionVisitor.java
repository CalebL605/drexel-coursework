package visitor;

import composite.*;

// Visitor interface for the expression tree
public interface ExpressionVisitor {
    // Visitor methods for each type of expression
    Object visitAtom(AtomExpr expr);
    Object visitAddSub(AddSubExpr expr);
    Object visitMulDiv(MulDivExpr expr);
}