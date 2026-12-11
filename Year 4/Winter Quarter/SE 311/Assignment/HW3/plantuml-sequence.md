# UML Sequence Diagram for KWIC Server-Client Interaction

```plantuml
@startuml
skinparam style strictuml

title KWIC Client Sequence Diagram

actor User
participant ":KWIC-Client" as Client
participant ":Socket" as Socket
participant ":KWIC-Server" as Server

' ===== Start =====
activate Server
User -> Client : Starts client
activate Client

Client -> User : Prompt user to enter keyword
User -> Client : Enters keyword

' ===== Connect to Server =====
Client -> Socket : Create socket connection to server
activate Socket
Socket --> Client : Returns

' ===== Send Keyword =====
Client -> Socket : Send keyword over socket
Socket <- Server : Receive keyword from client

' ===== Process Keyword =====
Server -> Server : Process keyword search

' ===== Receive Response =====
alt Keyword Found
    Server -> Socket : Send search results over socket
    Client -> Socket : Read search results from socket
    Client -> User : Display search results

else Keyword Not Found
    Server -> Socket : Send "not found" message over socket
    Client -> Socket : Read "not found" message from socket
    Client -> User : Display "[Keyword] not found."

else Server Timeout
    Server --> Socket : 30 second timeout
    Socket -> Client : SocketTimeoutException
    Client -> User : display "Error: The KWIC server is not responding."
end

' ===== Cleanup =====
User --> Client : Returns
Client -> Socket : Close socket connection
Socket --> Client : Returns
deactivate Socket

Client --> User : Client application exits
deactivate Client

deactivate Server

@enduml
```

```plantuml
@startuml
skinparam style strictuml

title KWIC Server Sequence Diagram

participant ":KWICServer" as Server
participant ":MasterControl" as MC
participant ":ServerLogger" as Logger
participant ":ServerSocket" as SS
participant ":Socket" as Socket
participant ":RequestHandler" as Handler
participant ":SocketOutputWriter" as SOW
participant ":KeywordSearch" as KS

' ===== Initialization =====
activate Server

Server -> MC : Initialize with config file
activate MC
MC -> MC : Load config and input lines
MC --> Server : Returns

Server -> Logger : Create server logger
activate Logger
Logger --> Server : Returns

Server -> SS : Create server socket on port
activate SS
SS --> Server : Returns

' ===== Accept Loop =====
loop For each client connection

    Server -> SS : Accept incoming connection
    SS -> Socket : Connect client socket
    activate Socket
    Socket --> Server : Returns

    Server -> Handler : Create handler with socket
    activate Handler
    Handler --> Server : Returns
    Server -> Handler : Start handler thread

    ' ===== Read Keyword =====
    Handler -> Socket : Read keyword from client socket
    Socket --> Handler : Returns keyword

    ' ===== Create Writer =====
    Handler -> SOW : Create writer with socket output stream
    activate SOW
    SOW --> Handler : Returns

    ' ===== Delegate Search =====
    Handler -> MC : Process keyword search with writer

    MC -> KS : Run keyword search on input lines
    activate KS
    KS --> MC : Returns matching lines
    deactivate KS

    ' ===== Write Response =====
    alt Keyword Found
        MC -> SOW : Write search results
        SOW -> Socket : Send results over socket
        Socket --> SOW : Returns
        SOW --> MC : Returns

    else Keyword Not Found
        MC -> SOW : Write not found message
        SOW -> Socket : Send not found message over socket
        Socket --> SOW : Returns
        SOW --> MC : Returns
    end

    MC --> Handler : Returns
    deactivate MC

    ' ===== Log Request =====
    Handler -> SOW : Check if search was successful
    SOW --> Handler : Returns result
    deactivate SOW

    Handler -> Logger : Log search request
    Logger -> Logger : Update counters and write log.txt
    Logger --> Handler : Returns

    ' ===== Cleanup =====
    Handler -> Socket : Close client socket
    Socket --> Handler : Returns
    deactivate Socket
    Handler --> Server : Handler thread exits
    deactivate Handler

end

' ===== Shutdown =====
note over Server, SS
    Ctrl+C: Shutdown server and close server socket
end note

deactivate SS
deactivate Server

@enduml
```
