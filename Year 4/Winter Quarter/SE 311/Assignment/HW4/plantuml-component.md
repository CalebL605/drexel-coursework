# PlantUML Component Diagram for Calculator Application

```plantuml
@startuml
left to right direction
allow_mixing

' ================================
' CLIENT COMPONENT (Black-Box View)
' ================================
component "Calculator Client" <<component>> as Client {
}

' ================================
' SERVER COMPONENT (Black-Box View)
' ================================
component "Calculator Server" <<component>> as Server {
    portout "Port 8080" as ServerPort
}

' ================================
' SOCKET INTERFACE
' ================================
() "Server Socket" as SOCK

' ================================
' SOCKET COMMUNICATION
' ================================
ServerPort -- SOCK : "Provides"
SOCK )-- Client : "Requires"

@enduml
```
