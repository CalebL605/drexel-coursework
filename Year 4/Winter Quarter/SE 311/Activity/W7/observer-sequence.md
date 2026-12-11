# KWIC - Observer Pattern Sequence Diagram

```plantuml
@startuml
skinparam style strictuml

actor User
participant "input : InteractiveInput" as Input
participant "controller : KWICController" as Controller
participant "storage : LineStorage" as Storage
participant "shifter : Shifter" as Shifter
participant "sorter : Sorter" as Sorter
participant "outputPanel : OutputGUIPanel" as Output
participant "keywordPanel : KeywordIndexGUIPanel" as Index

User -> Input : enters new line
activate Input

Input -> Controller : acceptInput()
activate Controller

Controller -> Storage : addOneLine()
activate Storage
Storage --> Controller
deactivate Storage

Controller -> Shifter : shiftAllLines()
activate Shifter
Shifter --> Controller
deactivate Shifter

Controller -> Sorter : sortLines()
activate Sorter
Sorter --> Controller
deactivate Sorter

' --- Observer Notification Phase ---
' The controller calls notify() inherited from KWICSubject
Controller -> Controller : notify()

' First Observer: OutputGUIPanel
Controller -> Output : actionPerformed()
activate Output
Output -> Output : displayAllSentences()
Output --> Controller
deactivate Output

' Second Observer: KeywordIndexGUIPanel
Controller -> Index : actionPerformed()
activate Index
Index -> Index : displayIndex()
Index --> Controller
deactivate Index

Controller --> Input
deactivate Controller

Input --> User
deactivate Input

@enduml
```
