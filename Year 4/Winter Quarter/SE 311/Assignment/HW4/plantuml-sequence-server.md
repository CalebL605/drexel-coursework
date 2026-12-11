# PlantUML Sequence Diagram of US3 in Calculator Client

```plantuml
@startuml 

participant ":ServerMain" as Main
participant ":EquationLog" as Log
participant ":ClientHandler" as Handler

activate Main
Main -> Log : create EquationLog()
activate Log
Log --> Main
Main -> Main : accept()
Main -> Handler : create ClientHandler(clientSocket, log)
activate Handler
Handler --> Main
Main -> Handler : start()
Handler -> Handler : readLine()
Handler -> Log : addEquation("4+5*6=34")
Log -> Log : displayStatus()
Log --> Handler
Handler -> Handler : readLine()

@enduml
```
