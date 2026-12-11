# Makefile for Mandelbrot Set Image Generation by Caleb Liang

# Compiler and flags
CC		:= g++
STD		:= -std=c++17
SRC		:= src
OBJ 	:= obj
BIN		:= bin
EXE		:= mandelbrot
TARGET 	:= $(BIN)/$(EXE)

# Phony targets
.PHONY: mandelbrot run e0.bmp e1.bmp e2.bmp e3.bmp e4.bmp clean

# Build target
$(EXE): $(TARGET)

$(TARGET): $(SRC)/main.cpp $(OBJ)/bmp.o $(OBJ)/threadPool.o $(OBJ)/mandelbrotTask.o
	mkdir -p $(BIN)
	$(CC) $(STD) -pthread -o $@ $^

# Object file targets
$(OBJ)/bmp.o: $(SRC)/bmp.cpp $(SRC)/bmp.h $(SRC)/pixel.h
	mkdir -p $(OBJ)
	$(CC) $(STD) -c -o $@ $(filter %.cpp,$^)

$(OBJ)/threadPool.o: $(SRC)/threadPool.cpp $(SRC)/threadPool.h $(SRC)/task.h
	mkdir -p $(OBJ)
	$(CC) $(STD) -c -o $@ $(filter %.cpp,$^)

$(OBJ)/mandelbrotTask.o: $(SRC)/mandelbrotTask.cpp $(SRC)/mandelbrotTask.h $(SRC)/task.h $(SRC)/bmp.h $(SRC)/pixel.h
	mkdir -p $(OBJ)
	$(CC) $(STD) -c -o $@ $(filter %.cpp,$^)

# Run targets
run: e0.bmp e1.bmp e2.bmp e3.bmp e4.bmp

e0.bmp: $(TARGET)
	./$(TARGET) -2 1 -1.5 1.5 e0.bmp

e1.bmp: $(TARGET)
	./$(TARGET) -0.5 0 0.3 1.2 e1.bmp

e2.bmp: $(TARGET)
	./$(TARGET) 0.3 0.4 0.6 0.7 e2.bmp

e3.bmp: $(TARGET)
	./$(TARGET) -0.2 0.0 -1.0 -0.9 e3.bmp

e4.bmp: $(TARGET)
	./$(TARGET) -0.05 -0.01 -1.01 -0.97 e4.bmp

# Clean target
clean:
	rm -rf $(OBJ) $(BIN)
	rm -f e0.bmp e1.bmp e2.bmp e3.bmp e4.bmp