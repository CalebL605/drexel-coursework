# PlantUML Sequence Diagram of US3 in Calculator Client

```plantuml
@startuml 

actor User
participant ":ClientMain" as Client
participant ":CalculatorView" as View
participant ":CalculatorContext" as Context
participant ":StartState" as S0
participant ":GettingFirst\nOperandState" as S1
participant ":WaitingForAddSub\nOperandState" as S2
participant ":GettingAddSub\nOperandState" as S3
participant ":WaitingForMulDiv\nOperandState" as S4
participant ":GettingMulDiv\nOperandState" as S5
participant ":AtomExpr" as A1
participant ":AddSubExpr" as AS
participant ":AtomExpr" as A2
participant ":MulDivExpr" as MD
participant ":AtomExpr" as A3
participant ":PrintVisitor" as PV
participant ":EvaluateVisitor" as EV
participant ":ServerConnection" as Server

== Application Start ==
User -> Client : starts application
activate Client
Client -> View : create CalculatorView
activate View
View --> Client
Client -> Context : create CalculatorContext
activate Context
Context --> Client
Client -> Server : create ServerConnection
activate Server
Server --> Client
Client -> User : shows calculator GUI
deactivate Client

== User clicks "4" ==
User -> View : clicks "4"
View -> Context : update("4")
Context -> S0 : handleDigit(context, "4")
activate S0
S0 -> A1 : create AtomExpr(4)
activate A1
A1 --> S0
S0 -> Context : printTree()
Context -> A1 : accept(pv)
A1 -> PV : visitAtom(atom1)
activate PV
PV --> A1 : "4"
deactivate PV
A1 --> Context : "4"
Context --> S0 : "4"
S0 -> Context : updateDisplay("4")
deactivate S0
Context -> View : setText("4")
View --> User

== User clicks "+" ==
User -> View : clicks "+"
View -> Context : update("+")
Context -> S1 : handleAddSub(context, "+")
activate S1
S1 -> AS : create AddSubExpr('+')
activate AS
AS -> AS : addLeft(atom1)
AS --> S1
S1 -> Context : printTree()
Context -> AS : accept(pv)
AS -> PV : visitAddSub(addSub)
activate PV
PV -> AS : getLeft()
AS --> PV : atom1
PV -> A1 : accept(pv)
A1 -> PV : visitAtom(atom1)
PV --> A1 : "4"
A1 --> PV : "4"
PV -> AS : getRight()
AS --> PV : null
PV --> AS : "4+"
deactivate PV
AS --> Context : "4+"
Context --> S1 : "4+" 
S1 -> Context : updateDisplay("4+")
deactivate S1
Context -> View : setText("4+")
View --> User

== User clicks "5" ==
User -> View : clicks "5"
View -> Context : update("5")
Context -> S2 : handleDigit(context, "5")
activate S2
S2 -> A2 : create AtomExpr(5)
activate A2
A2 --> S2
S2 -> AS : addRight(atom2)
AS --> S2
S2 -> Context : printTree()
Context -> AS : accept(pv)
AS -> PV : visitAddSub(addSub)
activate PV
PV -> AS : getLeft()
AS --> PV : atom1
PV -> A1 : accept(pv)
A1 -> PV : visitAtom(atom1)
PV --> A1 : "4"
A1 --> PV : "4"
PV -> AS : getRight()
AS --> PV : atom2
PV -> A2 : accept(pv)
A2 -> PV : visitAtom(atom2)
PV --> A2 : "5"
A2 --> PV : "5"
PV --> AS : "4+5"
deactivate PV
AS --> Context : "4+5"
Context --> S2 : "4+5"
S2 -> Context : updateDisplay("4+5")
deactivate S2
Context -> View : setText("4+5")
View --> User

== User clicks "*" ==
User -> View : clicks "*"
View -> Context : update("*")
Context -> S3 : handleMulDiv(context, "*")
activate S3
S3 -> MD : create MulDivExpr('*')
activate MD
MD --> S3
S3 -> AS : getRight()
AS --> S3 : atom2
S3 -> MD : addLeft(atom2)
MD --> S3
S3 -> AS : addRight(mulDiv)
AS --> S3
S3 -> Context : printTree()
Context -> AS : accept(pv)
AS -> PV : visitAddSub(addSub)
activate PV
PV -> AS : getLeft()
AS --> PV : atom1
PV -> A1 : accept(pv)
A1 -> PV : visitAtom(atom1)
PV --> A1 : "4"
A1 --> PV : "4"
PV -> AS : getRight()
AS --> PV : mulDiv
PV -> MD : accept(pv)
MD -> PV : visitMulDiv(mulDiv)
PV -> MD : getLeft()
MD --> PV : atom2
PV -> A2 : accept(pv)
A2 -> PV : visitAtom(atom2)
PV --> A2 : "5"
A2 --> PV : "5"
PV -> MD : getRight()
MD --> PV : null
PV --> MD : "5*"
MD --> PV : "5*"
PV --> AS : "4+5*"
deactivate PV
AS --> Context : "4+5*"
Context --> S3 : "4+5*"
S3 -> Context : updateDisplay("4+5*")
deactivate S3
Context -> View : setText("4+5*")
View --> User

== User clicks "6" ==
User -> View : clicks "6"
View -> Context : update("6")
Context -> S4 : handleDigit(context, "6")
activate S4
S4 -> A3 : create AtomExpr(6)
activate A3
A3 --> S4
S4 -> MD : addRight(atom3)
MD --> S4
S4 -> Context : printTree()
Context -> AS : accept(pv)
AS -> PV : visitAddSub(addSub)
activate PV
PV -> AS : getLeft()
AS --> PV : atom1
PV -> A1 : accept(pv)
A1 -> PV : visitAtom(atom1)
PV --> A1 : "4"
A1 --> PV : "4"
PV -> AS : getRight()
AS --> PV : mulDiv
PV -> MD : accept(pv)
MD -> PV : visitMulDiv(mulDiv)
PV -> MD : getLeft()
MD --> PV : atom2
PV -> A2 : accept(pv)
A2 -> PV : visitAtom(atom2)
PV --> A2 : "5"
A2 --> PV : "5"
PV -> MD : getRight()
MD --> PV : atom3
PV -> A3 : accept(pv)
A3 -> PV : visitAtom(atom3)
PV --> A3 : "6"
A3 --> PV : "6"
PV --> MD : "5*6"
MD --> PV : "5*6"
PV --> AS : "4+5*6"
deactivate PV
AS --> Context : "4+5*6"
Context --> S4 : "4+5*6"
S4 -> Context : updateDisplay("4+5*6")
deactivate S4
Context -> View : setText("4+5*6")
View --> User

== User clicks "=" ==
User -> View : clicks "="
View -> Context : update("=")
Context -> S5 : handleEquals(context)
activate S5
S5 -> Context : evaluateTree()
Context -> AS : accept(ev)
AS -> EV : visitAddSub(addSub)
activate EV
EV -> AS : getLeft()
AS --> EV : atom1
EV -> A1 : accept(ev)
A1 -> EV : visitAtom(atom1)
EV --> A1 : 4.0
A1 --> EV : 4.0
deactivate A1
EV -> AS : getRight()
AS --> EV : mulDiv
EV -> MD : accept(ev)
MD -> EV : visitMulDiv(mulDiv)
EV -> MD : getLeft()
MD --> EV : atom2
EV -> A2 : accept(ev)
A2 -> EV : visitAtom(atom2)
EV --> A2 : 5.0
A2 --> EV : 5.0
deactivate A2
EV -> MD : getRight()
MD --> EV : atom3
EV -> A3 : accept(ev)
A3 -> EV : visitAtom(atom3)
EV --> A3 : 6.0
A3 --> EV : 6.0
deactivate A3
EV --> MD : 30.0
MD --> EV : 30.0
deactivate MD
EV --> AS : 34.0
deactivate EV
AS --> Context : 34.0
deactivate AS
Context -> Server : sendEquation("4+5*6=34")
Server --> Context
Context --> S5 : 34.0
S5 -> Context : updateDisplay("34")
deactivate S5
Context -> View : setText("34")
View --> User

@enduml
```
