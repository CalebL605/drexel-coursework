# UML Component Diagram for KWIC System

```plantuml
@startuml
left to right direction
allow_mixing

' ================================
' CLIENT COMPONENT (White-Box View)
' ================================
component "KWIC Client" <<component>> as Client {
    ' ---- Internal Classes ----
    class KWICClient {
        -SERVER_ADDR : String
        -SERVER_PORT : int
        -TIMEOUT : int
        +main(args : String[]) : void
    }
}

' ================================
' SERVER COMPONENT (Black-Box View)
' ================================
component "KWIC Server" <<component>> as Server {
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

## Notes

- The KWIC Client component is shown in a white-box view, revealing its internal class structure, while the KWIC Server component is shown in a black-box view, hiding its internal implementation details.
- This choice was made for readability and clarity, as the server component contains many classes and showing them all in the diagram would make it cluttered and difficult to read. Please refer to the UML class diagram to see the internal structure of the server component in detail.
