# KWIC - Object-Oriented Architecture Sequence Diagram

```plantuml
@startuml
skinparam style strictuml

actor User

participant ":MasterControl" as MC
participant ":FileInput" as FI
participant ":LineStorage" as LS
participant ":CircularShifter" as CS
participant ":AscendingSorter" as AS
participant ":ConsoleOutput" as CO

User -> MC : Input file
activate MC

' Read input file
MC -> FI : Create input object
activate FI
FI -> FI : Read lines from file
FI -> LS : Save lines to line storage
activate LS
deactivate FI
LS --> MC : Returns to MasterControl

' Generate circular shifts
MC -> CS : Create shifter object
activate CS
CS -> LS : Gets all lines
CS -> CS : Generate the shifts
CS --> MC : Returns to MasterControl

' Alphabetize shifts
MC -> AS : Create sorter object
activate AS
AS -> CS : Gets all shifts
AS -> AS : Sort shifts
AS --> MC : Returns to MasterControl

' Produce output
MC -> CO : Create output object
activate CO
CO -> AS : Gets sorted shifts
deactivate LS
deactivate CS
deactivate AS
deactivate MC
CO -> User : Displays sorted shifts

@enduml
```
