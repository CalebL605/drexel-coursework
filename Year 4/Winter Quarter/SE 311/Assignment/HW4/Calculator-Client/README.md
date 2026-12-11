# SE 311 – Calculator Application

## Table of Contents

- [Author](#author)
- [Overview](#overview)
- [Server Instructions](#server-instructions)
- [Client Instructions](#client-instructions)

---

## Author

Name: Caleb Liang  
Email: <cjl356@drexel.edu>

---

## Overview

This project implements a **Calculator** application in Java.  

Does the following:

- Calculator Operations: support for addition, subtraction, multiplication, and division
- Calculator Display: The calculator has a display that is like a phone calculator, showing the whole expression being built before the equals button is pressed, and then showing the result after the equals button is pressed
- Server-Client Architecture: the calculator client communicates the calculations to a multi-threaded server which stores a log of it

---

## Server Instructions

From the Calculator-Server root directory, run:

```bash
javac -d out src/ServerMain.java src/*.java
```

Then create an executable JAR file named `calculator-server.jar`:

```bash
jar cfe calculator-server.jar ServerMain -C out .
```

To run the server application, use the following command:

```bash
java -jar calculator-server.jar
```

This will start the server and it will listen for incoming client connections on the specified port. The server will log all the calculator operations performed by the clients and the number of calculations processed and display it in the console.

---

## Client Instructions

From the Calculator-Client root directory, run:

```bash
javac -d out src/ClientMain.java src/composite/*.java src/gui/*.java src/network/*.java src/observer/*.java src/state/*.java src/visitor/*.java
```

Then create an executable JAR file named `calculator-client.jar`:

```bash
jar cfe calculator-client.jar ClientMain -C out .
```

To run the client application, use the following command:

```bash
java -jar calculator-client.jar
```

This will launch the calculator application. You can click on the buttons to input numbers and operations, and the display will update accordingly. The calculator supports basic arithmetic operations: addition (+), subtraction (-), multiplication (*), and division (/). You can also clear the display using the "C" button.
