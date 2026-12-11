main: main.o prim.o
	gcc $^ -o $@

main.o: main.c prim.h
	gcc -c $< -o $@

prim.o: prim.c prim.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe