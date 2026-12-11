/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date January 29 2024
	@section DESCRIPTION

	This is the implementation file for an Open Hash Table.
 */

#include "openHash.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

OpenHash* newOpenHash(int size){
    OpenHash* table = (OpenHash*)malloc(sizeof(OpenHash));
    table->size = size;
    table->data = (Node**)malloc(sizeof(Node*) * size);
    for(int i = 0; i < size; i++){
        table->data[i] = NULL;
    }
    return table;
}

int hash(char* word, int n){
    int total = 0;
    for(int i = 0; word[i] != 0; i++){
        char c = word[i];
        total = total + (int)c;
        total = total * 101;
        total = total % n;
    }
return total;
}

bool member(char* word, OpenHash* table){
    int index = hash(word, table->size);
    Node* current = table->data[index];
    while(current != NULL){
        if(strcmp(word, current->word) == 0){
            return true;
        }
        current = current->next;
    }
    return false;
}

void insert(char* word, OpenHash* table){
    if(!member(word, table)){
        int index = hash(word, table->size);
        Node* newNode = (Node*)malloc(sizeof(Node));
        newNode->word = strdup(word);
        newNode->next = table->data[index];
        table->data[index] = newNode;
    }
}

void deleteOpenHash(OpenHash* table) {
    for(int i = 0; i < table->size; i++){
        Node* current = table->data[i];
        while(current != NULL){
            Node* next = current->next;
            free(current);
            current = next;
        }
    }
    free(table->data);
    free(table);
}