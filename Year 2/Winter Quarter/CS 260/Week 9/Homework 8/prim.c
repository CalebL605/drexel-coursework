/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date March 5, 2024
	@section DESCRIPTION
 
	This file contains the implementation for a custom made heap data structure for Prim's Algorithm.
    It also contains the implementation of the Prim's Algorithm.
 */

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include "prim.h"

void prim(int** graph, int numNodes, int startNode){
    PrimHeap* myHeap = createPrimHeap(numNodes * numNodes); 
    bool* inMST = (bool*)malloc(numNodes * sizeof(bool));

    for(int i = 0; i < numNodes; i++){
        inMST[i] = false;
    }
    inMST[startNode] = true;

    for(int i = 0; i < numNodes; i++){
        if(graph[startNode][i] > 0){
            Edge edge = {startNode, i, graph[startNode][i]};
            insert(edge, myHeap);
        }
    }

    int totalWeight = 0;
    while(myHeap->size > 0){
        Edge minEdge = extractMin(myHeap);
        if(!isInMST(inMST, minEdge.to)){
            inMST[minEdge.to] = true;
            totalWeight += minEdge.weight;

            printf("Added %d\n", minEdge.to);
            if(minEdge.from < minEdge.to){
                printf("Using Edge (%d, %d) with weight %d\n", minEdge.from, minEdge.to, minEdge.weight);
            }else{
                printf("Using Edge (%d, %d) with weight %d\n", minEdge.to, minEdge.from, minEdge.weight);
            }

            for(int i = 0; i < numNodes; i++){
                if(graph[minEdge.to][i] > 0 && !isInMST(inMST, i)){
                    Edge edge = {minEdge.to, i, graph[minEdge.to][i]};
                    insert(edge, myHeap);
                }
            }
        }
    }

    printf("Total Weight: %d\n", totalWeight);
    free(inMST);
    deletePrimHeap(myHeap);
}

PrimHeap* createPrimHeap(int capacity){
    PrimHeap* heap = (PrimHeap*)malloc(sizeof(PrimHeap));
    heap->data = (Edge*)malloc(capacity * sizeof(Edge));
    heap->capacity = capacity;
    heap->size = 0;
    return heap;
}

void deletePrimHeap(PrimHeap* myHeap){
    free(myHeap->data);
    free(myHeap);
}

bool isInMST(bool* inMST, int node){
    return inMST[node];
}

Edge extractMin(PrimHeap* myHeap){
    Edge minEdge = myHeap->data[0];
    swap(myHeap, 0, myHeap->size - 1);
    myHeap->size--;
    downheap(myHeap, 0);
    return minEdge;
}

void downheap(PrimHeap* myHeap, int i){
    int leftIndex = leftChild(i);
    int rightIndex = rightChild(i);
    int minIndex;

    if(leftIndex >= myHeap->size){
        return;
    }

    if(rightIndex >= myHeap->size){
        minIndex = leftIndex;
    }else{
        if(myHeap->data[leftIndex].weight < myHeap->data[rightIndex].weight){
            minIndex = leftIndex;
        }else if(myHeap->data[leftIndex].weight > myHeap->data[rightIndex].weight){
            minIndex = rightIndex;
        }else{
            if(myHeap->data[leftIndex].from < myHeap->data[rightIndex].from){
                minIndex = leftIndex;
            }else if(myHeap->data[leftIndex].from > myHeap->data[rightIndex].from){
                minIndex = rightIndex;
            }else{
                if(myHeap->data[leftIndex].to < myHeap->data[rightIndex].to){
                    minIndex = leftIndex;
                }else{
                    minIndex = rightIndex;
                }
            }
        }
    }

    if(myHeap->data[i].weight > myHeap->data[minIndex].weight){
        swap(myHeap, i, minIndex);
        downheap(myHeap, minIndex);
    }
}

void insert(Edge edge, PrimHeap* myHeap){
    if(myHeap->size == myHeap->capacity){
        return;
    }
    myHeap->data[myHeap->size] = edge;
    myHeap->size++;
    upheap(myHeap, myHeap->size - 1);
}

void upheap(PrimHeap* myHeap, int i){
    int p = parent(i);
    if(p < 0){
        return;
    }

    int pVal = myHeap->data[p].weight;
    if(pVal <= myHeap->data[i].weight) {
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

void swap(PrimHeap* myHeap, int i, int j){
    Edge temp =  myHeap->data[i];
    myHeap->data[i] = myHeap->data[j];
    myHeap->data[j] = temp;
}