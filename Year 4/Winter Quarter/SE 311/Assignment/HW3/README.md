# SE 311 – KWIC System

## Table of Contents

- [Author](#author)
- [Overview](#overview)
- [DV8 Scores](#dv8-scores)
- [Standalone Application Instructions](#standalone-application-instructions)
- [Server-Client Application Instructions](#server-client-application-instructions)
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

In the server-client version of the KWIC system, only the keyword search functionality is supported. The multi-threaded server listens for incoming keyword search requests from clients, processes the requests using the KWIC system, and sends the results back to the clients.

---

## DV8 Scores

**HW 1**: PC = 26.22%, DL = 13.94%, M-score = 48.41%  
**HW 2**: PC = 17.45%, DL = 71.69%, M-score = 78.51%  
**HW 3**: PC = 17.01%, DL = 72.50%, M-score = 85.95%

---

## Standalone Application Instructions

From the KWIC-Server root directory, compile the source code by running the following command:

```bash
javac -d out src/Main.java src/Alphabetizer/*.java src/Controller/*.java src/Function/*.java src/Input/*.java src/Model/*.java src/Output/*.java src/Server/*.java 
```

Then package the compiled class files into an executable JAR file named `hw2.jar` with the entry point set to the `Main` class:

``` bash
jar cfe hw2.jar Main -C out .
```

To run the KWIC system as a standalone application, use any of the following commands:

```bash
java -jar hw2.jar kwic-processing <config.properties>
java -jar hw2.jar keyword-search <keyword> <config.properties>
java -jar hw2.jar index-generation <config.properties>
```

---

## Server-Client Application Instructions

From the KWIC-Server root directory, run:

```bash
javac -d out src/Main.java src/Alphabetizer/*.java src/Controller/*.java src/Function/*.java src/Input/*.java src/Model/*.java src/Output/*.java src/Server/*.java 
```

Then create an executable JAR file named `kwic-server.jar`:

``` bash
jar cfe kwic-server.jar Server.KWICServer -C out .
```

To run the server application, use the following command:

```bash
java -jar kwic-server.jar <config.properties>
```

Open a new terminal, navigate to the KWIC-Client root directory and run:

```bash
javac -d out src/KWICClient.java
```

Then create an executable JAR file named `kwic-client.jar`:

```bash
jar cfe kwic-client.jar KWICClient -C out .
```

To run the client application, use the following command:

```bash
java -jar kwic-client.jar
```

If the client application connected to the server, the client application will prompt the user to enter a keyword to search for. After entering the keyword, the client will send the search request to the server and display the results received from the server.

---

## Configuration

System behavior can be customized using the `config.properties` file in the KWIC-Server directory. This allows changes to input, output, alphabetization, and filter policies without modifying source code. Object mappings are also defined in this file for easy extension so do not modify it unless you understand the structure.

**Note**: In the server-client version of the KWIC system, the output method for the keyword search functionality is fixed to be the `SocketOutputWriter` which sends the results back to the client through the socket. The input method, alphabetization policy, and index filter for the keyword search functionality can still be configured through the `config.properties` file.

---

## Change Log

### HW 2 -> HW 3

1. **Keyword Search Update**: The `KeywordSearch` functionality was updated to use bracket highlighting instead of a double asterisk for the found keyword. This change was made to follow the example shown in the assignment to use brackets for highlighting.

2. **Server-Client Implementation**: A new server-client architecture was implemented for the KWIC system. This includes a multi-threaded server that listens for incoming keyword search requests from clients, processes the requests using the existing `KeywordSearch` functionality, and sends the results back to the clients through sockets. It also support a logging mechanism to log the total number of search requests and the number of successful search requests during the server's runtime.

3. **New Output Policy**: A new `SocketOutputWriter` class was implemented to handle output for the server application. This is a new concrete strategy implementation of the output strategy pattern that handles the output to a socket for the keyword search functionality.

4. **Master Control Update**: The `MasterControl` class was updated to include a new method for processing keyword search requests from the server. This method handles the logic for receiving the keyword search request, invoking the `KeywordSearch` functionality, and sending the results back to the client through the socket.

5. **UML Diagrams**: The UML class diagram was updated to reflect the change in the structure of the KWIC system on the server side. A UML component diagram was also added to show the new server-client architecture. I split the class and the component diagrams to make it easier to read. A UML sequence diagram was also added to illustrate the flow of a keyword search request from the client to the server and back to the client.

6. **Documentation**: The README was updated to include instructions for compiling and running the server-client version of the KWIC system, as well as an overview of the changes made in HW 3.

7. **DSM**: The Design Structure Matrix (DSM) was updated to reflect the new dependencies and structure of the system after the changes made in HW 3. The DSM and the cluster file can be found in the `DV8` directory as `KWIC_Server_Client.dv8-dsm` and `KWIC_Server_Client.dv8-clsx`. The old DSM files from HW 1 and HW 2 will remain in the `DV8/hw1` and `DV8/hw2` directories for reference.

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
