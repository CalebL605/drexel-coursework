# Maze UML Class Diagram

```plantuml
@startuml
skinparam classAttributeIconSize 0
skinparam linetype ortho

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

class MazeGame {
  +CreateMaze()
  +LoadMaze()
}

MapSite <|-- Room
MapSite <|-- Wall
MapSite <|-- Door

Maze "1" *-- "*" Room : rooms
Room "1" o-- "*" MapSite : mapsites
Door --> Room

MazeGame ..> Maze
MazeGame ..> Room
MazeGame ..> Door
MazeGame ..> Wall
@enduml
```
