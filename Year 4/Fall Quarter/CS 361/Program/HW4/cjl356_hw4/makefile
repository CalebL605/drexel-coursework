# Makefile for thread race program by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
TARGET 	:= $(BIN)/race

# Phony targets
.PHONY: run test2 test4 test10 doc clean

# Build target
$(TARGET): $(SRC)/main.cpp $(OBJ)/semaphore.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Build object
$(OBJ)/semaphore.o: $(SRC)/semaphore.cpp $(SRC)/semaphore.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

# Run targets
run: test2 test4 test10

test2:
	./$(TARGET) 2

test4:
	./$(TARGET) 4

test10:
	./$(TARGET) 10

# Document target
doc:
	doxygen config
	cd latex && make

# Clean target
clean:
	rm -rf $(OBJ) $(BIN)
	rm -rf html latex