# Client–Server KWIC System – Component Diagram

```plantuml
@startuml
skinparam linetype ortho
allow_mixing

' ================================
' Interfaces
' ================================
interface "IKWICService" as IKWIC
interface "SocketInterface" as ISocket

' ================================
' CLIENT COMPONENT (White-Box View)
' ================================
component "KWIC Client" as Client {

  ' ---- Internal Classes ----
  class ClientApp {
      +main()
  }

  class KWICClientProxy {
      +sendRequest()
      +receiveResponse()
  }

  ClientApp --> KWICClientProxy
}

' Client requires KWIC service
Client --> IKWIC : requires

' ================================
' SERVER COMPONENT (Black-Box View)
' ================================
component "KWIC Server" as Server

' Server provides KWIC service
Server --> IKWIC : provides

' ================================
' SOCKET COMMUNICATION
' ================================
Client -[hidden]-> Server

Client --> ISocket : requires
Server --> ISocket : provides

@enduml
```
