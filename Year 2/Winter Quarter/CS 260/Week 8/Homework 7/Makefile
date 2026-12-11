main: main.o huffmanHeap.o
	gcc $^ -o $@

main.o: main.c huffmanHeap.h
	gcc -c $< -o $@

huffmanHeap.o: huffmanHeap.c huffmanHeap.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe