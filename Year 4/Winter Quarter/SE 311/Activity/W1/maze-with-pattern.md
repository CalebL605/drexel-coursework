# Maze with Abstract Factory Pattern UML Class Diagram

```plantuml
@startuml
skinparam classAttributeIconSize 0
skinparam linetype ortho
skinparam nodesep 50

class MapSite {
  +Enter()
}

class Room {
  -roomNumber : int
  +Enter()
  +GetSide()
  +SetSide()
}

class Wall {  
  +Enter()
}

class Door {
  -isOpen : boolean
  -room1 : Room
  -room2 : Room
  +Enter()
}

class Maze {
  -roomNumber
  +AddRoom()
  +RoomNo() : Room
}

MapSite <|-- Room
MapSite <|-- Wall
MapSite <|-- Door

Maze "1" *-- "*" Room : rooms
Room "1" *-- "*" MapSite : mapsites
Door --> Room

class EnchantedRoom
class BombedRoom
class EnchantedWall
class BombedWall
class EnchantedDoor
class BombedDoor

abstract MazeFactory {
  +makeMaze() : Maze
  +makeWall() : Wall
  +makeRoom() : Room
  +makeDoor() : Door
}

class EnchantedMazeFactory {
  +makeMaze() : Maze
  +makeWall() : Wall
  +makeRoom() : Room
  +makeDoor() : Door
}

class BombedMazeFactory {
  +makeMaze() : Maze
  +makeWall() : Wall
  +makeRoom() : Room
  +makeDoor() : Door
}

Room <|-- EnchantedRoom
Room <|-- BombedRoom
Wall <|-- EnchantedWall
Wall <|-- BombedWall
Door <|-- EnchantedDoor
Door <|-- BombedDoor

MazeFactory <|-- EnchantedMazeFactory
MazeFactory <|-- BombedMazeFactory

MazeFactory ..> Room
MazeFactory ..> Wall
MazeFactory ..> Door
MazeFactory ..> Maze

EnchantedMazeFactory ..> EnchantedRoom
EnchantedMazeFactory ..> EnchantedWall
EnchantedMazeFactory ..> EnchantedDoor
EnchantedMazeFactory ..> Maze

BombedMazeFactory ..> BombedRoom
BombedMazeFactory ..> BombedWall   
BombedMazeFactory ..> BombedDoor
BombedMazeFactory ..> Maze

class MazeGameCreator {
  +createMaze(in MazeFactory factory) : Maze
}

MazeGameCreator ..> MazeFactory : <<uses>>
MazeGameCreator ..> EnchantedMazeFactory : <<uses>>
MazeGameCreator ..> BombedMazeFactory : <<uses>>

note top of MazeFactory
    Abstract Factory
end note

note top of EnchantedMazeFactory
    Concrete Factory
end note

note top of BombedMazeFactory
    Concrete Factory
end note

note top of MazeGameCreator
    Client
end note

note top of Room
    Abstract Product
end note

note top of Wall
    Abstract Product
end note

note top of Door
    Abstract Product
end note

note top of EnchantedRoom
    Concrete Product
end note

note top of BombedRoom
    Concrete Product
end note

note top of EnchantedWall
    Concrete Product
end note

note top of BombedWall
    Concrete Product
end note

note top of EnchantedDoor
    Concrete Product
end note

note top of BombedDoor
    Concrete Product
end note

@enduml
```
