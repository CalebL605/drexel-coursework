/**
    @mainpage
    @section Description
 
    This program is a Prim's Algorithm implementation to find the MST of graphs.
 */
/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date March 5, 2024
	@section DESCRIPTION
 
	This file contains the main function that calls the Prim's Algortithm and a function to read files.
 */

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include "prim.h"

/**
 Reads files and stores the graph data into a 2D array
 @param filename is the name of the file to read
 @param numNodes is number of nodes in the file
 @return a multidimensional graph array 
 */
int** readGraphFromFile(char* filename, int* numNodes);

int main(){
    char filename[100];
    int startNode;

    printf("Enter File Containing Graph:\n");
    scanf("%s", filename);
    printf("Enter Starting Node:\n");
    scanf("%d", &startNode);

    int numNodes;
    int** graph = readGraphFromFile(filename, &numNodes);

    printf("Running Prim's Algorithm\n");
    printf("Input File: %s\n", filename);
    printf("Starting Node: %d\n", startNode);

    prim(graph, numNodes, startNode);

    for(int i = 0; i < numNodes; i++){
        free(graph[i]);
    }
    free(graph);

    return 0;
}

int** readGraphFromFile(char* filename, int* numNodes){
    FILE* file = fopen(filename, "r");
    fscanf(file, "%d", numNodes);

    int** graph = (int**)malloc(*numNodes * sizeof(int*));
    for(int i = 0; i < *numNodes; i++){
        graph[i] = (int*)calloc(*numNodes, sizeof(int));
    }

    int from;
    int to;
    int weight;
    while(fscanf(file, "%d %d %d", &from, &to, &weight) != EOF){
        graph[from][to] = weight;
        graph[to][from] = weight;
    }

    fclose(file);
    return graph;
}
