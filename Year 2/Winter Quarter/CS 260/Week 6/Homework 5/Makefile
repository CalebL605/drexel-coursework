main: main.o bst.o heightExp.o
	gcc $^ -o $@

main.o: main.c bst.h heightExp.h
	gcc -c $< -o $@

bst.o: bst.c bst.h
	gcc -c $< -o $@

heightExp.o: heightExp.c heightExp.h
	gcc -c $< -o $@

run: main
	.\main.exe

clean:
	del *.o

cleanall: clean
	del main.exe