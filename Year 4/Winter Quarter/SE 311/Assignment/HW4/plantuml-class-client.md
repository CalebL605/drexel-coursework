# PlantUML Class Diagram for Calculator Client

```plantuml
@startuml
left to right direction

' ============================================================
' DRIVER
' ============================================================
class ClientMain {
    + {static} main(args: String[]): void
}

' ============================================================
' SHARED PATTERN OR NOT IN ANY PATTERN
' ============================================================
class CalculatorContext <<State::Context, Observer::ConcreteObserver>> {
    - currentState: CalculatorState
    - root: Expression
    - currentDigits: String
    - displayPanel: DisplayPanel
    - serverConnection: ServerConnection
    + setState(state: CalculatorState): void
    + getState(): CalculatorState
    + update(input: String): void
    + setRoot(expr: Expression): void
    + getRoot(): Expression
    + setCurrentDigits(digits: String): void
    + getCurrentDigits(): String
    + evaluateTree(): double
    + printTree(): String
    + updateDisplay(): void
    + sendToServer(equation: String): void
    + reset(): void
}

class ServerConnection {
    - socket: Socket
    - out: PrintWriter
    + ServerConnection(host: String, port: int)
    + sendEquation(equation: String): void
    + close(): void
}

class DisplayPanel {
    - textField: JTextField
    + setText(text: String): void
    + getText(): String
}

CalculatorContext -right-> DisplayPanel
CalculatorContext -right-> ServerConnection
ClientMain -right-> CalculatorContext

' ============================================================
' OBSERVER PATTERN
' ============================================================
package "<<Observer Pattern>>" {

    interface CalculatorSubject <<Observer::Subject>> {
        + addObserver(observer: CObserver): void
        + removeObserver(observer: CObserver): void
        + notifyObservers(input: String): void
    }

    interface CalculatorObserver <<Observer::Observer>> {
        + update(input: String): void
    }

    class CalculatorView <<Observer::ConcreteSubject>> {
        - observers: List<CObserver>
        - displayPanel: DisplayPanel
        + CalculatorView()
        + addObserver(observer: CObserver): void
        + removeObserver(observer: CObserver): void
        + notifyObservers(input: String): void
        + getDisplayPanel(): DisplayPanel
    }

    CalculatorView .right.|> CalculatorSubject
    CalculatorContext .right.|> CalculatorObserver
    CalculatorSubject o-up- CalculatorObserver
}

CalculatorView -right-> DisplayPanel
ClientMain --> CalculatorView

' ============================================================
' STATE PATTERN
' ============================================================
package "<<State Pattern>>" {

    interface CalculatorState <<State::State>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class StartState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class GettingFirstOperandState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class WaitingForAddSubOperandState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class GettingAddSubOperandState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class WaitingForMulDivOperandState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class GettingMulDivOperandState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    class ResultState <<State::ConcreteState>> {
        + handleDigit(context: CalculatorContext, digit: String): void
        + handleAddSub(context: CalculatorContext, op: String): void
        + handleMulDiv(context: CalculatorContext, op: String): void
        + handleEquals(context: CalculatorContext): void
        + handleClear(context: CalculatorContext): void
    }

    CalculatorState <|.left. StartState
    CalculatorState <|.. GettingFirstOperandState
    CalculatorState <|.. WaitingForAddSubOperandState
    CalculatorState <|.. GettingAddSubOperandState
    CalculatorState <|.. WaitingForMulDivOperandState
    CalculatorState <|.. GettingMulDivOperandState
    CalculatorState <|.right. ResultState
}

CalculatorContext -down-> CalculatorState

' ============================================================
' COMPOSITE PATTERN
' ============================================================
package "<<Composite Pattern>>" {

    abstract class Expression <<Composite::Component>> {
        + {abstract} accept(visitor: ExpressionVisitor): Object
        + addLeft(expr: Expression): void
        + addRight(expr: Expression): void
        + getLeft(): Expression
        + getRight(): Expression
        + getOperator(): char
    }

    class AddSubExpr <<Composite::Composite>> {
        - left: Expression
        - right: Expression
        - operator: char
        + AddSubExpr(op: char)
        + accept(visitor: ExpressionVisitor): Object
        + addLeft(expr: Expression): void
        + addRight(expr: Expression): void
        + getLeft(): Expression
        + getRight(): Expression
        + getOperator(): char
    }

    class MulDivExpr <<Composite::Composite>> {
        - left: Expression
        - right: Expression
        - operator: char
        + MulDivExpr(op: char)
        + accept(visitor: ExpressionVisitor): Object
        + addLeft(expr: Expression): void
        + addRight(expr: Expression): void
        + getLeft(): Expression
        + getRight(): Expression
        + getOperator(): char
    }

    class AtomExpr <<Composite::Leaf>> {
        - value: double
        + AtomExpr(value: double)
        + accept(visitor: ExpressionVisitor): Object
        + getValue(): double
        + setValue(value: double): void
    }

    Expression <|-up- AddSubExpr
    Expression <|-up- MulDivExpr
    AddSubExpr o-- Expression
    MulDivExpr o-- Expression
    Expression <|-up- AtomExpr
}

CalculatorContext -up-> Expression

' ============================================================
' VISITOR PATTERN
' ============================================================
package "<<Visitor Pattern>>" {
    interface ExpressionVisitor <<Visitor::Visitor>> {
        + visitAtom(expr: AtomExpr): Object
        + visitAddSub(expr: AddSubExpr): Object
        + visitMulDiv(expr: MulDivExpr): Object
    }

    class EvaluateVisitor <<Visitor::ConcreteVisitor>> {
        + visitAtom(expr: AtomExpr): Object
        + visitAddSub(expr: AddSubExpr): Object
        + visitMulDiv(expr: MulDivExpr): Object
    }

    class PrintVisitor <<Visitor::ConcreteVisitor>> {
        + visitAtom(expr: AtomExpr): Object
        + visitAddSub(expr: AddSubExpr): Object
        + visitMulDiv(expr: MulDivExpr): Object
    }

    ExpressionVisitor <|.up. EvaluateVisitor
    ExpressionVisitor <|.up. PrintVisitor
}

Expression -left-> ExpressionVisitor

@enduml
```
