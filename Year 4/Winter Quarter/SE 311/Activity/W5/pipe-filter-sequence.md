# KWIC - Pipe and Filter Architecture Sequence Diagram

```plantuml
@startuml

actor User

participant "Input Filter" as IF
participant ":Pipe1" as P1
participant "Circular Shift Filter" as SF
participant ":Pipe2" as P2
participant "Alphabetizing Filter" as AF
participant ":Pipe3" as P3
participant "Output Filter" as OF

User -> IF : Provide input file
activate IF
IF -> P1 : stream of lines
deactivate IF
activate P1
SF -> P1 : Read lines
deactivate P1
activate SF
SF -> P2 : stream of circular shifts
deactivate SF
activate P2
AF -> P2 : Read circular shifts
deactivate P2
activate AF
AF -> P3 : Stream of sorted shifts
deactivate AF
activate P3
OF -> P3 : Read sorted shifts
deactivate P3
activate OF
OF -> User : formatted output
deactivate OF

@enduml
```
