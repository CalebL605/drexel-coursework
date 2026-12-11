/**
    @mainpage
    @section Description
 
    This program is a Huffman Encoding algorithm implementation to encode files.
 */
/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date February 27, 2024
	@section DESCRIPTION
 
	This file contains the main function that reads the files and calls the Huffman Encoding algortithm.
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "huffmanHeap.h"

int main() {
    char filename[100];
    printf("Enter File Name to read:\n");
    scanf("%s", filename);
    float* count = countLetters(filename);

    int total = 0;
    for(int i = 0; i < 128; i++){
        total = total + count[i];
    }

    HuffmanHeap* heap = makeHuffmanHeap(128);
    for(int i = 0; i < 128; i++){
        if(count[i] > 0){
            HuffmanNode* node = newHuffmanNode(i, count[i] / total);
            insert(node, heap);
        }
    }

    while(size(heap) != 1){
        HuffmanNode* left = min(heap);
        deletemin(heap);
        HuffmanNode* right = min(heap);
        deletemin(heap);
        HuffmanNode* tree = merge(left,right);
        insert(tree, heap);
    }

    HuffmanNode* final = min(heap);
    deletemin(heap);

    HuffmanCode* bank = generateCodes(final);
    printHuffmanCodes(bank);


    deleteHuffmanHeap(heap);
    deleteHuffmanCode(bank);
    deleteHuffmanNode(final);
    return 0;
}