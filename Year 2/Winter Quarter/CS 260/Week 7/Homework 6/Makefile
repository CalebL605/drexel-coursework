main: main.o heap.o sortTests.o
	gcc $^ -o $@

main.o: main.c heap.h sortTests.h
	gcc -c $< -o $@

heap.o: heap.c heap.h
	gcc -c $< -o $@

sortTests.o: sortTests.c sortTests.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe