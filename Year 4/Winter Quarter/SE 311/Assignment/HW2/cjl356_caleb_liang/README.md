# SE 311 – KWIC System

## Table of Contents

- [Author](#author)
- [Overview](#overview)
- [Compile](#compile)
- [Package](#package)
- [Execute](#execute)
- [Configuration](#configuration)
- [Change Log](#change-log)

---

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

## Package

After compiling, run the following command in the same root directory:

``` bash
jar cfe hw2.jar Main -C out .
```

This command packages the compiled class files into a JAR file named `hw2.jar`.

---

## Execute

To run the KWIC system, use any of the following commands:

```bash
java -jar hw2.jar kwic-processing <config.properties>
java -jar hw2.jar keyword-search <keyword> <config.properties>
java -jar hw2.jar index-generation <config.properties>
```

---

## Configuration

System behavior can be customized using the `config.properties` file. This allows changes to input, output, alphabetization, and filter policies without modifying source code. Object mappings are also defined in this file for easy extension so do not modify it unless you understand the structure.

---

## Change Log

### HW 1 -> HW 2

1. **Configuration File**: Changes were made to the `config.properties` file to follow the required structure in the assignment.

2. **Configuration Handling**: The old `SystemConfig` and `SystemFactory` classes were removed. A new `KWICObjectLoader` and `OptionReader` were implemented to handle configuration loading and object instantiation based on the new configuration file structure.

3. **Policy Updates**: The input, output, and alphabetizer policies were updated to include the new options specified in the assignment. The three policies were already implemented as strategy patterns, so I just had to add a concrete class for each new option.

4. **Index Filter**: An index filter feature was added to the `IndexGeneration` functionality. This allows filtering out trivial words from the generated index based on configurations specified in the `config.properties` file. This DOES NOT affect the other functionalities.

5. **Prompts to Arguments**: A complete overhaul of the command-line interface was done to switch from interactive prompts to command-line arguments for specifying the operation mode and necessary parameters. Changes were made to the `Main` class to parse these arguments and invoke the appropriate functionality. `CommandProcessor` was removed as it was no longer needed and in favor for a `MasterControl` class to manage the overall control flow.

6. **Function Update**: The `CircularShift`, `KeywordSearch`, and `IndexGeneration` classes were updated to be used without needing to create an instance of the class. Their methods were changed to static methods to facilitate this. This change was made because these classes do not need to maintain any state and only provide functionality.

7. **File Naming**: File names were updated for better clarity of its purpose. The class `KWIC` was renamed to `CircularShift` to better reflect its functionality. The UML Class Design file `module-design-plantuml.md` was renamed to `plantuml-class-design.md` to better indicate its content.

8. **Documentation**: The README and UML diagrams were updated to reflect the changes made in HW 2.

9. **DSM**: The Design Structure Matrix (DSM) was updated to reflect the new dependencies and structure of the system after the changes made in HW 2. The DSM and the cluster file can be found in the `dv8` directory as `hw2_dsm.dv8-dsm` and `hw2_dsm.dv8-clsx`. The old DSM files from HW 1 will remain in the `dv8/hw1` directory for reference.
