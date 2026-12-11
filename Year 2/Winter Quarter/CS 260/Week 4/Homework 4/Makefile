main: main.o openHash.o 
	gcc $^ -o $@

main.o: main.c openHash.h 
	gcc -c $< -o $@

openHash.o: openHash.c openHash.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe