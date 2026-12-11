# UML Class Diagram for KWIC Server

```plantuml
@startuml
!pragma layout smetana
skinparam nodesep 50
skinparam ranksep 60

' =============================
' Core Entry & Control
' =============================
class Main {
    +main(args : String[]) : void
}

class MasterControl {
    -lines : List<String>
    -outputWriter : OutputWriter
    -alphabetizer : Alphabetizer
    -trivialWords : Set<String>
    -initialized : boolean
    +MasterControl(configFilePath : String)
    +isInitialized() : boolean
    +processKwic() : void
    +processKeywordSearch(keyword : String) : void
    +processIndexGeneration() : void
}

class OptionReader {
    -userOptions : HashMap<String, String>
    -kwicObjLoader : KWICObjectLoader
    +readOptions(configPath : String) : void
    +validateOptions() : boolean
    +getObjectFromKey(keyStr : String) : Object
    +getObjectFromStr(objStr : String) : Object
    +getString(keyStr : String) : String
    +getBoolean(keyStr : String) : boolean
    +getTrivialWords() : Set<String>
}

class KWICObjectLoader {
    +loadObject(className : String) : Object
    +loadObject(className : String, paramTypes : Class<?>[], paramValues : Object[]) : Object
}

Main ..> MasterControl
MasterControl .right.> OptionReader
OptionReader o-up- KWICObjectLoader

' =============================
' Server
' =============================
class KWICServer {
    -PORT : static final int
    +main(args : String[]) : void
}

class RequestHandler {
    -socket : Socket
    -masterControl : MasterControl
    -logger : ServerLogger
    +RequestHandler(socket : Socket, masterControl : MasterControl, logger : ServerLogger)
    +run() : void
}

class ServerLogger {
    -logFilePath : String
    -totalRequests : int
    -successfulRequests : int
    +ServerLogger(logFilePath : String)
    +logRequest(successful : boolean) : void
}

KWICServer --> RequestHandler
RequestHandler --> MasterControl
RequestHandler --> ServerLogger

' =============================
' Input Strategy
' =============================
interface InputReader {
    +readInput(path : String) : List<String>
}

class TextInputReader {
    +readInput(path : String) : List<String>
}

class CSVInputReader {
    +readInput(path : String) : List<String>
}

InputReader <|.up. TextInputReader
InputReader <|.up. CSVInputReader
MasterControl -left-> InputReader

' =============================
' Output Strategy
' =============================
interface OutputWriter {
    +writeCircularShiftOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

class ConsoleOutputWriter {
    +writeCircularShiftOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

class TextOutputWriter {
    -outputFileName : String
    +TextOutputWriter()
    +TextOutputWriter(outputFileName : String)
    +writeCircularShiftOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

class SocketOutputWriter {
    -socketOutput : PrintStream
    +SocketOutputWriter(socketOutput : PrintStream)
    +writeCircularShiftOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

OutputWriter <|.. ConsoleOutputWriter
OutputWriter <|.. TextOutputWriter
OutputWriter <|.. SocketOutputWriter
MasterControl o-- OutputWriter

' =============================
' Alphabetizing Strategy
' =============================
interface Alphabetizer {
    +alphabetizeLines(lines : List<Line>) : List<Line>
    +alphabetizeIndices(indices : List<KeywordIndex>) : List<KeywordIndex>
}

class AscendingAlphabetizer {
    -ignoreCase : boolean
    +AscendingAlphabetizer()
    +AscendingAlphabetizer(ignoreCase : boolean)
    +alphabetizeLines(lines : List<Line>) : List<Line>
    +alphabetizeIndices(indices : List<KeywordIndex>) : List<KeywordIndex>
}

class DescendingAlphabetizer {
    -ignoreCase : boolean
    +DescendingAlphabetizer()
    +DescendingAlphabetizer(ignoreCase : boolean)
    +alphabetizeLines(lines : List<Line>) : List<Line>
    +alphabetizeIndices(indices : List<KeywordIndex>) : List<KeywordIndex>
}

Alphabetizer <|.. AscendingAlphabetizer
Alphabetizer <|.. DescendingAlphabetizer
MasterControl o-- Alphabetizer

' =============================
' Functions
' =============================
class CircularShift {
    -alphabetizer : Alphabetizer
    +CircularShift(alphabetizer : Alphabetizer)
    +runCircularShift(lines : List<String>) : List<Line>
}

class IndexGeneration {
    -alphabetizer : Alphabetizer
    +IndexGeneration(alphabetizer : Alphabetizer)
    +runIndexGeneration(lines : List<String>) : List<KeywordIndex>
}

class KeywordSearch {
    +KeywordSearch()
    +runKeywordSearch(lines : List<String>, keyword : String) : List<Line>
}

class Filter {
    +filterTrivialWords(indices : List<KeywordIndex>, trivialWords : Set<String>) : List<KeywordIndex>
}

MasterControl --> CircularShift
MasterControl --> IndexGeneration
MasterControl --> KeywordSearch
MasterControl --> Filter
CircularShift --> Alphabetizer
IndexGeneration --> Alphabetizer

' =============================
' Data Model
' =============================
class Line {
    -lineContent : String
    -lineNumber : int
    +Line(lineContent : String, lineNumber : int)
    +toString() : String
    +getLineContent() : String
    +getLineNumber() : int
}

class KeywordIndex {
    -keyword : String
    -lineNumbers : List<Integer>
    +KeywordIndex(keyword : String, lineNumbers : List<Integer>)
    +toString() : String
    +getKeyword() : String
    +getLineNumbers() : List<Integer>
    +addLineNumber(lineNumber : int) : void
}

CircularShift ..> Line
KeywordSearch ..> Line
IndexGeneration ..> KeywordIndex
Filter ..> KeywordIndex

' =============================
' Labels
' =============================
note top of MasterControl
    Context
end note

note top of Alphabetizer
    Strategy Interface
end note

note bottom of AscendingAlphabetizer
    Concrete Strategy
end note

note bottom of DescendingAlphabetizer
    Concrete Strategy
end note

note top of InputReader
    Strategy Interface
end note

note bottom of TextInputReader
    Concrete Strategy
end note

note bottom of CSVInputReader
    Concrete Strategy
end note

note top of OutputWriter
    Strategy Interface
end note

note bottom of ConsoleOutputWriter
    Concrete Strategy
end note

note bottom of TextOutputWriter
    Concrete Strategy
end note

note bottom of SocketOutputWriter
    Concrete Strategy
end note

@enduml
```

## Explanation of Design Choices

My design will accommodate future changes by utilizing the Strategy Pattern for input reading, output writing, and alphabetizing functionalities. This allows for easy substitution of different strategies without modifying the core logic of the application. I also employ something similar to a Factory Method Pattern to encapsulate the creation of these strategy objects based on configuration settings from a configuration file. This way, if the new policies are added, the core processing logic does not need to be refactored to accommodate them.
