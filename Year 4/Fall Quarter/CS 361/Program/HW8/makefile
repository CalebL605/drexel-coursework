# Makefile for Sequence Generation by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
EXE		:= sequence
TARGET 	:= $(BIN)/$(EXE)

# Phony targets
.PHONY: test7 test9 test11 test13 clean

# Build target
$(EXE): $(TARGET)

$(TARGET): $(SRC)/main.cpp $(OBJ)/threadPool.o $(OBJ)/sequenceTask.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Build objects
$(OBJ)/threadPool.o: $(SRC)/threadPool.cpp $(SRC)/threadPool.h $(SRC)/channel.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

$(OBJ)/sequenceTask.o: $(SRC)/sequenceTask.cpp $(SRC)/sequenceTask.h
	mkdir -p $(OBJ)
	${CC} ${STD} -c -o $@ $(filter %.cpp,$^)

# Run targets
test3: $(EXE)
	./$(TARGET) 3 seq3.txt

test5: $(EXE)
	./$(TARGET) 5 seq5.txt

test7: $(EXE)
	./$(TARGET) 7 seq7.txt

test9: $(EXE)
	./$(TARGET) 9 seq9.txt

test11: $(EXE)
	./$(TARGET) 11 seq11.txt

test13: $(EXE)
	./$(TARGET) 13 seq13.txt

test15: $(EXE)
	./$(TARGET) 15 seq15.txt

test17: $(EXE)
	./$(TARGET) 17 seq17.txt

test19: $(EXE)
	./$(TARGET) 19 seq19.txt

# Clean targets
clean:
	rm -rf $(OBJ) $(BIN)

cleanall: clean
	rm -f seq*.txt