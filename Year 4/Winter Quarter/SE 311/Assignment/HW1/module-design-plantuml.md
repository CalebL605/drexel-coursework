# Module Design (UML Class Diagram)

```plantuml
@startuml
skinparam linetype ortho

' =============================
' Core Entry & Control
' =============================
class Main {
    +main(args : String[]) : void
}

class CommandProcessor {
    -lines : List<String>
    -kwic : KWIC
    -keywordSearch : KeywordSearch
    -indexGeneration : IndexGeneration
    -outputWriter : OutputWriter
    +CommandProcessor(inputReader : InputReader, outputWriter : OutputWriter, alphabetizer : Alphabetizer, inputFilePath : String)
    +processCommands() : void
}

class SystemConfig {
    -properties : Properties
    +SystemConfig(configFilePath : String)
    +getInputType() : String
    +getOutputType() : String
    +getAlphabetizerOrder() : String
    +isAlphabetizerIgnoreCase() : boolean
    +isindexFilterEnabled() : boolean
}

class SystemFactory {
    -config : SystemConfig
    +SystemFactory(configFilePath : String)
    +createInputReader() : InputReader
    +createOutputWriter() : OutputWriter
    +createAlphabetizer() : Alphabetizer
}

Main ..> SystemFactory
Main ..> CommandProcessor
SystemFactory *-- SystemConfig

' =============================
' Input Strategy
' =============================
interface InputReader {
    +readInput(path : String) : List<String>
}

class TextInputReader {
    +readInput(path : String) : List<String>
}

InputReader <|.. TextInputReader
SystemFactory --> InputReader
CommandProcessor --> InputReader

' =============================
' Output Strategy
' =============================
interface OutputWriter {
    +writeKWICOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

class ConsoleOutputWriter {
    +writeKWICOutput(lines : List<Line>) : void
    +writeKeywordSearchOutput(lines : List<Line>, keyword : String) : void
    +writeIndexGenerationOutput(indices : List<KeywordIndex>) : void
}

OutputWriter <|.. ConsoleOutputWriter
SystemFactory --> OutputWriter
CommandProcessor --> OutputWriter

' =============================
' Alphabetizing Strategy
' =============================
interface Alphabetizer {
    +alphabetizeLines(lines : List<Line>) : List<Line>
    +alphabetizeIndices(indices : List<KeywordIndex>) : List<KeywordIndex>
}

class AscendingAlphabetizer {
    +alphabetizeLines(lines : List<Line>) : List<Line>
    +alphabetizeIndices(indices : List<KeywordIndex>) : List<KeywordIndex>
}

Alphabetizer <|.. AscendingAlphabetizer
SystemFactory --> Alphabetizer
CommandProcessor --> Alphabetizer

' =============================
' KWIC Processing
' =============================
class KWIC {
    -alphabetizer : Alphabetizer
    +KWIC(alphabetizer : Alphabetizer)
    +runKWIC(lines : List<String>) : List<Line>
}

CommandProcessor o-- KWIC
Alphabetizer <.. KWIC

' =============================
' Index Generation
' =============================
class IndexGeneration {
    -alphabetizer : Alphabetizer
    +IndexGeneration(alphabetizer : Alphabetizer)
    +runIndexGeneration(lines : List<String>) : List<KeywordIndex>
}

CommandProcessor o-- IndexGeneration
Alphabetizer <.. IndexGeneration

' =============================
' Keyword Search
' =============================
class KeywordSearch {
    +KeywordSearch()
    +runKeywordSearch(lines : List<String>, keyword : String) : List<Line>
}

CommandProcessor o-- KeywordSearch

' =============================
' Data Model
' =============================
class Line {
    -lineContent : String
    -lineNumber : int
    +toString() : String
    +getLineContent() : String
    +getLineNumber() : int
}

class KeywordIndex {
    -keyword : String
    -lineNumbers : List<Integer>
    +toString() : String
    +getKeyword() : String
    +getLineNumbers() : List<Integer>
}

KWIC ..> Line
KeywordSearch ..> Line
IndexGeneration ..> KeywordIndex

' =============================
' Labels
' =============================
note top of CommandProcessor
    Context
end note

note top of Alphabetizer
    Strategy Interface
end note

note bottom of AscendingAlphabetizer
    Concrete Strategy
end note

note top of InputReader
    Strategy Interface
end note

note bottom of TextInputReader
    Concrete Strategy
end note

note top of OutputWriter
    Strategy Interface
end note

note bottom of ConsoleOutputWriter
    Concrete Strategy
end note

@enduml
```

## Explanation of Design Choices

My design will accommodate future changes by utilizing the Strategy Pattern for input reading, output writing, and alphabetizing functionalities. This allows for easy substitution of different strategies without modifying the core logic of the application. I also employ something similar to a Factory Method Pattern to encapsulate the creation of these strategy objects based on configuration settings from a configuration file. This way, if the new policies are added, the core processing logic does not need to be refactored to accommodate them.
