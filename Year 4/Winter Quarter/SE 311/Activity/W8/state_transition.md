# HW4 Calculator - State Transition Diagram

```plantuml
@startuml

[*] --> Start

' 1. START
Start --> FirstOperand : digit
Start --> Start : C
Start --> Start : +,-,*,/,=

' 2. FIRST OPERAND
FirstOperand --> FirstOperand : digit
FirstOperand --> AddSubOperator : +,-
FirstOperand --> MulDivOperator : *,/
FirstOperand --> Result : = 
FirstOperand --> Start : C

' 3. LOW PRECEDENCE OPERATOR SEEN
AddSubOperator --> SecondOperandAfterAddSub : digit
AddSubOperator --> AddSubOperator : +,-
AddSubOperator --> MulDivOperator : *,/ 
AddSubOperator --> Start : C

' 4. HIGH PRECEDENCE OPERATOR SEEN
MulDivOperator --> SecondOperandAfterMulDiv : digit
MulDivOperator --> MulDivOperator : *,/
MulDivOperator --> Start : C

' 5. SECOND OPERAND AFTER +,-
SecondOperandAfterAddSub --> SecondOperandAfterAddSub : digit
SecondOperandAfterAddSub --> AddSubOperator : +,- 
SecondOperandAfterAddSub --> MulDivOperator : *,/
SecondOperandAfterAddSub --> Result : = 
SecondOperandAfterAddSub --> Start : C

' 6. SECOND OPERAND AFTER *,/
SecondOperandAfterMulDiv --> SecondOperandAfterMulDiv : digit
SecondOperandAfterMulDiv --> AddSubOperator : +,- 
SecondOperandAfterMulDiv --> MulDivOperator : *,/ 
SecondOperandAfterMulDiv --> Result : = 
SecondOperandAfterMulDiv --> Start : C

' 7. RESULT
Result --> FirstOperand : digit
Result --> AddSubOperator : +,-
Result --> MulDivOperator : *,/
Result --> Result : =
Result --> Start : C

@enduml
```
