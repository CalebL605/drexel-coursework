/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date February 27, 2024
	@section DESCRIPTION
 
	This file contains the interface for a Huffman heap data structure.
 */

#ifndef _HUFFMAN_HEAP_H_
#define _HUFFMAN_HEAP_H_

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

/**
 Counts each letter in the file
 @param filename the name of the file to be read
 @return a float pointer to an array of counts
 */
float* countLetters(char* filename);

/* Type Definitions for the file */
typedef struct HuffmanNode HuffmanNode;
typedef struct HuffmanHeap HuffmanHeap;
typedef struct HuffmanCode HuffmanCode;

/**
	A structure to represent a single node in a Huffman Heap Data Structure.
 */
struct HuffmanNode{
    int data;/**< The ASCII character at this point in the Huffman Heap.*/
    float frequency;/**< The frequency of the ASCII character.*/
    HuffmanNode *left;/**< The left child of this node.*/
    HuffmanNode *right;/**< The right child of this node.*/
};

/**
	A structure to represent a Huffman Heap Data Structure.
 */
struct HuffmanHeap{
	HuffmanNode** data;/**< A pointer to my root Huffman node in my Huffman Heap. */
	int maxSize;/**< The maximum size of the heap before it needs to be resized.*/
	int currentSize;/**< The current number of items in the array. */
};

/**
	A structure to represent a Huffman Code.
 */
struct HuffmanCode{
	int* data;/**< Array of ASCII characters in the Huffman Heap.*/
    float* frequency;/**< Array of frequency of the ASCII characters.*/
	char** code;/**< Array of Huffman Codes of each ASCII character. */
};


/**
 Create a new empty Huffman Heap
 @return A pointer to the new heap
 */
HuffmanHeap* makeHuffmanHeap(int capacity);

/**
 Create a node to store ASCII character and its frequency
 @param data the ASCII character stored in the node
 @param frequency the frequency of the ASCII character
 @return a pointer to a huffman node 
 */
HuffmanNode* newHuffmanNode(int data, float frequency);

/**
 Free all memory used by the heap
 @param myHeap is the heap to free
 */
void deleteHuffmanHeap(HuffmanHeap* myHeap);

/**
 Frees the memory in the Huffman node
 @param root is the node to delete
 */
void deleteHuffmanNode(HuffmanNode* node);

/**
 Frees the memory in the code bank
 @param bank is the code bank to be deleted
 */
void deleteHuffmanCode(HuffmanCode* bank);

/**
 Ask if the heap is currently empty
 @param myHeap is a pointer to the heap
 @return true if empty and false otherwise
 */
bool empty(HuffmanHeap* myHeap);

/**
 What is the smallest value in the heap?
 @param myHeap is the heap to find min of
 @return The smallest node in the heap
 */
HuffmanNode* min(HuffmanHeap* myHeap);

/**
 Delete the minimum from the heap
 @param myHeap is the heap to delete from
 */
void deletemin(HuffmanHeap* myHeap);

/**
 Downheap starting at the node at index i
 @param myHeap is the heap to modify
 @param i is the index to start from
 */
void downheap(HuffmanHeap* myHeap, int i);

/**
 Insert value x into the Heap
 @param node is the node to insert
 @param myHeap is the heap to insert into
 */
void insert(HuffmanNode* node, HuffmanHeap* myHeap);

/**
 Upheap starting at node indexed to i
 @param myHeap is the heap to fix
 @param i is the index of the node to start upheaping at
 */
void upheap(struct HuffmanHeap* myHeap,int i);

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
 Returns the size of the heap
 @param myHeap is the heap to count size of
 @return size of heap
 */
int size(HuffmanHeap* myHeap);

/**
 Swap the values at indexes i and j in the heap.
 @param myHeap is the heap to modify
 @param i is the first index to swap
 @param j is the second index to swap with
 */
void swap(HuffmanHeap* myHeap, int i, int j);

/**
 Merges two nodes into one tree
 @param left left node of the tree
 @param right right node of the tree
 @return pointer to the root of the tree
 */
HuffmanNode* merge(HuffmanNode* left, HuffmanNode* right);

/**
 Print the table with the ASCII character, percent, and Huffman code
 @param bank is the code bank of ASCII characters
 */
void printHuffmanCodes(HuffmanCode* bank);

/**
 Generate Huffman Codes of each ASCII character
 @param root is the root of the tree to generate code
 @return an array of huffman codes
 */
HuffmanCode* generateCodes(HuffmanNode* root);

/** 
 Recursice helper function to help generate Huffman codes
 @param node is the node in the tree
 @param code is the code that gets recursively built up
 @param depth is how deep we are in the tree
 @param bank is the code bank where we store the codes in 
 */
void generateCodeHelper(HuffmanNode* node, char* code, int depth, HuffmanCode* bank);

/**
 Print the tree in inorder, preorder, and postorder for debug
 @param root is the root of the tree to print
 */
void printHuffmanTree(HuffmanNode* root);

/**
 Recursively print the tree inorder. End with a space.
 @param current is the node to print
 */
void inorderWalker(HuffmanNode* current);

/**
 Recursively print the tree preorder. End with a space.
 @param current is the node to print
 */
void preorderWalker(HuffmanNode* current);

/**
 Recursively print the tree postorder. End with a space
 @param current is the node to print
 */
void postorderWalker(HuffmanNode* current);

#endif