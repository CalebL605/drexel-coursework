# Makefile for noodle bar program by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
TARGET 	:= $(BIN)/noodlebar

# Phony targets
.PHONY: run test1 test2 test3 clean

# Build target
$(TARGET): $(SRC)/main.cpp $(OBJ)/semaphore.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Build object
$(OBJ)/semaphore.o: $(SRC)/semaphore.cpp $(SRC)/semaphore.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

# Run targets
run: test1 test2 test3 

test1:
	./$(TARGET) 10

test2:
	./$(TARGET) 20

test3:
	./$(TARGET) 100

# Clean target
clean:
	rm -rf $(OBJ) $(BIN)