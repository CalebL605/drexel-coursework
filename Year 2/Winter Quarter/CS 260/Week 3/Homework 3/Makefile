main: main.o queue.o 
	gcc $^ -o $@

main.o: main.c queue.h 
	gcc -c $< -o $@

queue.o: queue.c queue.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe