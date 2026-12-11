/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date 2/21/2024
	@section DESCRIPTION
 
	This file contains the implementation for a heap data structure.
 
	It also includes heapSort which uses the heap to sort an array.
 */

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include "heap.h"

void heapSort(int* array, int size){
    Heap* myHeap = makenull(size);

    for(int i = 0; i < size; i++){
        insert(array[i], myHeap);
    }

    for(int i = 0; i < size; i++){
        array[i] = min(myHeap);
        deletemin(myHeap);
    }
    
    deleteHeap(myHeap);
}

Heap* makenull(int capacity){
    Heap* myHeap = (Heap*)malloc(sizeof(Heap));
    myHeap->data = (int*)malloc(sizeof(int)*capacity);
    myHeap->maxSize = capacity;
    myHeap->currentSize = 0;
    return myHeap;
}

void deleteHeap(Heap* myHeap){
    free(myHeap->data);
    free(myHeap);
}

bool empty(Heap* myHeap){
    if(myHeap->currentSize == 0){
        return true;
    }
    return false;
}

int min(Heap* myHeap){
    if(empty(myHeap)){
        return -1; 
    }
    return myHeap->data[0];
}

void deletemin(Heap* myHeap){
    if(empty(myHeap)){
        return;
    }
    swap(myHeap, 0, myHeap->currentSize - 1);
    myHeap->currentSize--;
    downheap(myHeap, 0);
}

void downheap(Heap* myHeap, int i){
    int leftIndex = leftChild(i);
    int rightIndex = rightChild(i);
    int minIndex;

    if(leftIndex >= myHeap->currentSize){
        return;
    }

    if(rightIndex >= myHeap->currentSize){
        minIndex = leftIndex;
    }else{
        if(myHeap->data[leftIndex] < myHeap->data[rightIndex]){
            minIndex = leftIndex;
        }else{
            minIndex = rightIndex;
        }
    }

    if(myHeap->data[i] > myHeap->data[minIndex]){
        swap(myHeap, i, minIndex);
        downheap(myHeap, minIndex);
    }
}

void insert(int x, Heap* myHeap){
    if(myHeap->currentSize == myHeap->maxSize){
        return;
    }
    myHeap->data[myHeap->currentSize] = x;
    myHeap->currentSize++;
    upheap(myHeap, myHeap->currentSize - 1);
}

void upheap(struct Heap* myHeap,int i){
    int p = parent(i);
    if(p < 0){
        return;
    }

    int pVal = myHeap->data[p];
    if(pVal <= myHeap->data[i]){
        return;
    }

    swap(myHeap, i, p);
    upheap(myHeap, p);
}

int parent(int n){
    if(n == 0){
        return -1;
    }
    return (n - 1) / 2;
}

int leftChild(int n){
    return n * 2 + 1;
}

int rightChild(int n){
    return n * 2 + 2;
}

void swap(Heap* myHeap, int i, int j){
    int temp =  myHeap->data[i];
    myHeap->data[i] = myHeap->data[j];
    myHeap->data[j] = temp;
}

void printHeap(Heap* myHeap){
    printf("Heap Current Size: %d\n",myHeap->currentSize);
    printf("Heap Max Size: %d\n",myHeap->maxSize);
    printf("Contents:\n");
    for(int i=0; i < myHeap->currentSize; i++){
        printf("%d ",myHeap->data[i]);
    }
    printf("\n");
}