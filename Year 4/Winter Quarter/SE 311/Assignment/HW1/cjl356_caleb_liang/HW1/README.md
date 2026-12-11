# SE 311 – KWIC System

## Author

Name: Caleb Liang  
Email: <cjl356@drexel.edu>

---

## Overview

This project implements a **Key Word in Context (KWIC)** system in Java.  
The program reads an input file containing sentences and supports:

- KWIC Processing: generate all circular shift of the input lines
- Keyword Search: search for lines containing a specific keyword
- Index Generation: create an index of keywords

---

## Compile

From the project root directory, run:

```bash
javac -d out src/Main.java src/Controller/*.java src/Input/*.java src/Output/*.java src/Model/*.java src/Function/*.java src/Alphabetizer/*.java
```

This command compiles the source files and places the compiled class files into the `out` directory.

---

## Run

### Windows

```batch
java -cp out Main inputs\sample.txt
```

### macOS / Linux

```bash
java -cp out Main inputs/sample.txt
```

---

## Console Commands

After the program starts, the following commands are supported:

Generates and prints all circularly shifted lines in alphabetical order:  

```text
kwic
```

Searches for the keyword in the original sentences and highlights matches:

```text
search <keyword>
```

Generates and prints a keyword index with corresponding line numbers:

```text
index
```

Displays the list of available commands:

```text
help
```

Exits the program:

```text
exit (or Ctrl+C)
```  

---

## Configuration

System behavior can be customized using the `config.properties` file. This allows changes to input methods, output methods, and alphabetization policies without modifying source code.
