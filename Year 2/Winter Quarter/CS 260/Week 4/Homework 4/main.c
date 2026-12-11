/**
	@mainpage CS 260 - Homework 04
	@section DESCRIPTION

	This program will find all the unique words in a text file.
 */
/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date January 29 2024
	@section DESCRIPTION

	This file takes in the text file and user input and output the
    total number of unique words and the total number of words.
 */

#include "openHash.h"
#include <stdio.h>
#include <ctype.h>

int main(){
    int size;
    char filename[255];
    char word[255];
    int wordCount;
    int uniqueCount;

    printf("Enter Size of Hash Table:\n");
    scanf("%d", &size);

    printf("Enter Name of File:\n");
    scanf("%s", &filename);

    FILE* file = fopen(filename, "r");
    OpenHash* table = newOpenHash(size);

    while(fscanf(file, "%s", word) == 1){
        int j = 0;
        int validWord = 0;
        for(int i = 0; word[i] != '\0'; i++){
            if(isalpha(word[i])){
                word[j++] = tolower(word[i]);
                validWord = 1;
            }
        }
        word[j++] = '\0';

        if(!validWord){
            continue;
        }
        
        if(!member(word, table)){
            insert(word, table);
            uniqueCount++;
        }
        wordCount++;
    }

    printf("Total Words: %d\n", wordCount);
    printf("Unique Words: %d\n", uniqueCount);
    printf("Hash Size: %d\n", size);

    for(int i = 0; i < size; i++){
        Node* current = table->data[i];
        int count = 0;
        while(current != NULL){
            count++;
            current = current->next;
        }
        printf("Row %d contains %d values.\n", i, count);
    }

    double avgLen = (double)uniqueCount / size;
    printf("Average Length: %.2lf\n", avgLen);

    deleteOpenHash(table);
    fclose(file);
    return 0;
}