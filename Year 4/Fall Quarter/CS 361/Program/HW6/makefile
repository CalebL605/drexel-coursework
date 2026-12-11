# Makefile for Trapped on an Island Simulation by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
EXE		:= island
TARGET 	:= $(BIN)/$(EXE)

# Phony targets
.PHONY: run clean

# Build target
$(EXE): $(TARGET)

$(TARGET): $(SRC)/main.cpp $(OBJ)/semaphore.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Build object
$(OBJ)/semaphore.o: $(SRC)/semaphore.cpp $(SRC)/semaphore.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

# Run target
run: 
	./$(TARGET) 7 9

# Clean target
clean:
	rm -rf $(OBJ) $(BIN)