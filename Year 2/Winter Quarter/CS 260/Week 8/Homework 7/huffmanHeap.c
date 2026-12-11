/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date February 27, 2024
	@section DESCRIPTION
 
	This file contains the implementation for a Huffman heap data structure.
 */

#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <string.h>

#include "huffmanHeap.h"

float* countLetters(char* filename){
    float* count = (float*)calloc(128, sizeof(float));
    FILE* file = fopen(filename, "r");

    int c;
    while((c = fgetc(file)) != EOF){
        if(c >= 0 && c <= 127){
            count[c]++;
        }
    }

    fclose(file);
    return count;
}

HuffmanHeap* makeHuffmanHeap(int capacity){
	HuffmanHeap* myHeap = (HuffmanHeap*)malloc(sizeof(HuffmanHeap));
    myHeap->data = (HuffmanNode**)malloc(sizeof(HuffmanNode*) * capacity);
    myHeap->maxSize = capacity;
    myHeap->currentSize = 0;
    return myHeap;
}

HuffmanNode* newHuffmanNode(int data, float frequency){
    HuffmanNode* node = (HuffmanNode*)malloc(sizeof(HuffmanNode));
    node->data = data;
    node->frequency = frequency;
    node->left = NULL;
    node->right = NULL;
    return node;
}

void deleteHuffmanHeap(HuffmanHeap* myHeap){
    if(myHeap == NULL){
        return;
    }
    free(myHeap);
}

void deleteHuffmanNode(HuffmanNode* node){
    if(node == NULL){
        return;
    }

    deleteHuffmanNode(node->left);
    deleteHuffmanNode(node->right);
    free(node);
}

void deleteHuffmanCode(HuffmanCode* bank){
    if(bank == NULL){
        return;
    }

    for(int i = 0; i < 128; i++){
        if(bank->code[i] != NULL){
            free(bank->code[i]);
        }
    }

    free(bank->data);
    free(bank->frequency);
    free(bank->code);
    free(bank);
}

bool empty(HuffmanHeap* myHeap){
    if(myHeap->currentSize == 0){
        return true;
    }
    return false;
}

HuffmanNode* min(HuffmanHeap* myHeap){
    if(empty(myHeap)){
        return NULL; 
    }
    return myHeap->data[0];
}

void deletemin(HuffmanHeap* myHeap){
    if(empty(myHeap)){
        return;
    }
    swap(myHeap, 0, myHeap->currentSize - 1);
    myHeap->currentSize--;
    downheap(myHeap, 0);
}

void downheap(HuffmanHeap* myHeap, int i){
    int leftIndex = leftChild(i);
    int rightIndex = rightChild(i);
    int minIndex;

    if(leftIndex >= myHeap->currentSize){
        return;
    }

    if(rightIndex >= myHeap->currentSize){
        minIndex = leftIndex;
    }else{
        if(myHeap->data[leftIndex]->frequency < myHeap->data[rightIndex]->frequency){
            minIndex = leftIndex;
        }else{
            minIndex = rightIndex;
        }
    }

    if(myHeap->data[i]->frequency > myHeap->data[minIndex]->frequency){
        swap(myHeap, i, minIndex);
        downheap(myHeap, minIndex);
    }
}

void insert(HuffmanNode* node, HuffmanHeap* myHeap){
	if(myHeap->currentSize == myHeap->maxSize){
        return;
    }
    myHeap->data[myHeap->currentSize] = node;
    myHeap->currentSize++;
    upheap(myHeap, myHeap->currentSize - 1);
}

void upheap(HuffmanHeap* myHeap, int i){
    int p = parent(i);
    if(p < 0){
        return;
    }

    float pFreq = myHeap->data[p]->frequency;
    if(pFreq <= myHeap->data[i]->frequency){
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

int size(HuffmanHeap* myHeap){
	return myHeap->currentSize;
}

void swap(HuffmanHeap* myHeap, int i, int j){
    HuffmanNode* temp =  myHeap->data[i];
    myHeap->data[i] = myHeap->data[j];
    myHeap->data[j] = temp;
}

HuffmanNode* merge(HuffmanNode* left, HuffmanNode* right){
    HuffmanNode* root = newHuffmanNode(0, left->frequency + right->frequency);
    root->left = left;
    root->right = right;
    return root;
}

void printHuffmanCodes(HuffmanCode* bank){  
    printf("| ASCII | Percent | Code |\n");
    printf("| ----- | ------- | ---- |\n");
    for (int i = 0; i < 128; i++) {
        if (bank->code[i] != NULL) {
            printf("| %5d | %.5f | %s |\n", bank->data[i], bank->frequency[i], bank->code[i]);
        }
    }
}

HuffmanCode* generateCodes(HuffmanNode* root){
    HuffmanCode* bank = (HuffmanCode*)malloc(sizeof(HuffmanCode));
    bank->data = (int*)malloc(sizeof(int) * 128);
    bank->frequency = (float*)malloc(sizeof(float) * 128);
    bank->code = (char**)malloc(sizeof(char*) * 128);

    for(int i = 0; i < 128; i++){
        bank->data[i] = -1;
        bank->frequency[i] = 0.0;
        bank->code[i] = NULL;
    }

    char* code = (char*)malloc(sizeof(char) * 128);
    generateCodeHelper(root, code, 0, bank);
    free(code);
    return bank;
}

void generateCodeHelper(HuffmanNode* node, char* code, int depth, HuffmanCode* bank){
    if(node == NULL){
        return;
    }

    if(node->left == NULL && node->right == NULL){
        code[depth] = '\0';
        bank->data[node->data] = node->data; // Store the data matching the index
        bank->frequency[node->data] = node->frequency;
        bank->code[node->data] = (char*)malloc(sizeof(char) * (depth + 1));
        strcpy(bank->code[node->data], code);
    }

    if(node->left != NULL){
        code[depth] = '0';
        generateCodeHelper(node->left, code, depth + 1, bank);
    }
    if(node->right != NULL){
        code[depth] = '1';
        generateCodeHelper(node->right, code, depth + 1, bank);
    }
}

void printHuffmanTree(HuffmanNode* root){
    printf("Preorder: ");
    preorderWalker(root);
    printf("\n");

    printf("Inorder: ");
    inorderWalker(root);
    printf("\n");

    printf("Postorder: ");
    postorderWalker(root);
    printf("\n");
}

void preorderWalker(HuffmanNode* current){
    if(current != NULL){
        printf("%f ", current->frequency);
        preorderWalker(current->left);
        preorderWalker(current->right);
    }
}

void inorderWalker(HuffmanNode* current){
    if(current != NULL){
        inorderWalker(current->left);
        printf("%f ", current->frequency);
        inorderWalker(current->right);
    }
}

void postorderWalker(HuffmanNode* current){
    if(current != NULL){
        postorderWalker(current->left);
        postorderWalker(current->right);
        printf("%f ", current->frequency);
    }
}