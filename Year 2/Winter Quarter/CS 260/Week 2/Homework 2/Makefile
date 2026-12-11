main: main.o sort.o sortTests.o
	gcc $^ -o $@

main.o: main.c sort.h sortTests.h
	gcc -c $< -o $@

sort.o: sort.c sort.h
	gcc -c $< -o $@

sortTests.o: sortTests.c sortTests.h
	gcc -c $< -o $@

clean:
	del *.o

cleanall: clean
	del main.exe