/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date January 29 2024
	@section DESCRIPTION

	This is the header file for an Open Hash Table.
 */

#ifndef _OPEN_HASH_H_
#define _OPEN HASH_H_
#include <stdbool.h>

/**
	A structure to represent a single node in a one directional linked list.
 */
struct Node {
    char *word;    /**< The word stored at this node. */
    struct Node *next; /**< A pointer to the next node in the list. */
};
// Give the struct a short name
typedef struct Node Node;

/**
	A structure to represent an Open Hash Table.
 */
struct OpenHash {
    Node** data; /**< Pointer to the pointers in the Open Hash Table. */
    int size;    /**< The size of the Open Hash Table. */
};
// Give the struct a short name
typedef struct OpenHash OpenHash;

/**
    Create a new Hash table based around an array
    of size elements.
    @param size is the size the array the table is built with
    @return a pointer to the struct
*/
OpenHash* newOpenHash(int size);

/**
    The hash function for strings.
    @param word is a null terminated character array
    @param n is the size of the array
    @return the hashed index for the string
*/
int hash(char* word, int n);

/**
    Ask if string is in the table
    @param word is a null terminated character array
    @param table is the Hash Table to search
    @return true if found and false if not
*/
bool member(char* word, OpenHash* table);

/**
    Insert a string into the table. Ignore duplicates.
    @param word is a null terminated character array
    @param table is the Hash Table to search
*/
void insert(char* word, OpenHash* table);

/**
    Deletes the Open Hash Table and frees the memory.
    @param table is the Hash Table to be deleted
*/
void deleteOpenHash(OpenHash* table);

#endif