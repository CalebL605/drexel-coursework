# PlantUML Class Diagram for Calculator Server

```plantuml
@startuml

class ServerMain {
    - PORT: int = 8080
    + {static} main(args: String[]): void
}

class EquationLog {
    - equations: List<String>
    - equationCount: int
    + EquationLog()
    + addEquation(equation: String): void
    + displayStatus(): void
}

class ClientHandler <<Runnable>> {
    - socket: Socket
    - log: EquationLog
    - in: BufferedReader
    + ClientHandler(socket: Socket, log: EquationLog)
    + run(): void
}

ServerMain --> EquationLog
ServerMain "1" --> "0..*" ClientHandler
ClientHandler --> EquationLog
@enduml
```
