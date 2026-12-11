# Makefile for Concurrent File Search by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
EXE		:= search
TARGET 	:= $(BIN)/$(EXE)

# Phony targets
.PHONY: clean

# Build target
$(EXE): $(TARGET)

$(TARGET): $(SRC)/main.cpp $(OBJ)/threadPool.o $(OBJ)/searchTask.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Build objects
$(OBJ)/threadPool.o: $(SRC)/threadPool.cpp $(SRC)/threadPool.h $(SRC)/channel.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

$(OBJ)/searchTask.o: $(SRC)/searchTask.cpp $(SRC)/searchTask.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

# Clean target
clean:
	rm -rf $(OBJ) $(BIN)