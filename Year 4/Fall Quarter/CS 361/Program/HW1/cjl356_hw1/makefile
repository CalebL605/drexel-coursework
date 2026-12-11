# Makefile for monty program by Caleb Liang

# Compiler and flags
CC       := g++
CC_FLAGS := -std=c++17 -pthread
SRC_DIR  := src
BIN_DIR  := bin
TARGET   := $(BIN_DIR)/monty
SRC      := $(SRC_DIR)/monty.cpp

# Phony targets
.PHONY: monty none cat test16 test100 test2000 test10000 clean

# Build target
$(TARGET): $(SRC)
	@mkdir -p $(BIN_DIR)
	$(CC) $(CC_FLAGS) -o $(TARGET) $(SRC)

# Default target
monty: $(TARGET)

# Run targets
none: monty
	./$(TARGET)

cat: monty
	./$(TARGET) cat

test16: monty
	./$(TARGET) 16

test100: monty
	./$(TARGET) 100

test2000: monty
	./$(TARGET) 2000

test10000: monty
	./$(TARGET) 10000

# Clean target
clean:
	@rm -rf $(BIN_DIR)