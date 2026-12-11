/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date March 5, 2024
	@section DESCRIPTION
 
	This file contains the interface for a custom made heap data structure for Prim's Algorithm.
    It also contains the interface for the Prim's Algorithm function.
 */

#ifndef _PRIM_H_
#define _PRIM_H_

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

/**
 Find the MST of a graph through Prim's Algorithm 
 @param graph is the graph to find the MST on
 @param numNodes is number of nodes there are in the graph
 @param startNode is the starting node
 */
void prim(int** graph, int numNodes, int startNode);

/* Type Definitions for the file */
typedef struct Edge Edge;
typedef struct PrimHeap PrimHeap;

/**
	A structure to represent an edge in a Graph Data Structure.
 */
struct Edge{
    int from;/**< The from node connected by the edge.*/
    int to;/**< The to node connected by the edge.*/
    int weight;/**< The weight of the edge.*/
};

/**
	A structure to represent an edge in a Graph Data Structure.
 */
struct PrimHeap{
    Edge* data;/**< The array of edges.*/
    int capacity;/**< The max size of the heap.*/
    int size;/**< The current size of the heap.*/
};

/**
 Create a new empty Prim Heap
 @return A pointer to the new heap
 */
PrimHeap* createPrimHeap(int capacity);

/**
 Free all memory used by the heap
 @param myHeap is the heap to free
 */
void deletePrimHeap(PrimHeap* myHeap);

/**
 Ask if the heap is currently empty
 @param myHeap is a pointer to the heap
 @return true if empty and false otherwise
 */
bool empty(PrimHeap* myHeap);

/**
 Checks if the node is in the MST
 @param inMST is the bool that checks if node in MST
 @param node is the node to check
 @return true if the node is present and false otherwise
 */
bool isInMST(bool* inMST, int node);

/**
 Extracts the minimum value in the heap
 @param myHeap is the heap to extract min from
 @return The smallest node in the heap
 */
Edge extractMin(PrimHeap* myHeap);

/**
 Downheap starting at the node at index i
 @param myHeap is the heap to modify
 @param i is the index to start from
 */
void downheap(PrimHeap* myHeap, int i);

/**
 Insert value x into the Heap
 @param edge is the node to insert
 @param myHeap is the heap to insert into
 */
void insert(Edge edge, PrimHeap* myHeap);

/**
 Upheap starting at node indexed to i
 @param myHeap is the heap to fix
 @param i is the index of the node to start upheaping at
 */
void upheap(PrimHeap* myHeap, int i);

/**
 What is the index of node n's parent?
 @param n is the child node's index
 @return n's parent's index
 */
int parent(int n);

/**
 What index contains the left child of n?
 @param n is the index of the parent
 @return the index of the left child of n
 */
int leftChild(int n);

/**
 What index contains the right child of n?
 @param n is the index of the parent
 @return the index of the right child of n
 */
int rightChild(int n);

/**
 Swap the values at indexes i and j in the heap.
 @param myHeap is the heap to modify
 @param i is the first index to swap
 @param j is the second index to swap with
 */
void swap(PrimHeap* myHeap, int i, int j);

#endif