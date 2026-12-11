/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date February 15 2024
	@section DESCRIPTION

	This is the implementation file for a Binary Search Tree Class.
 */

#include "bst.h"
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

BST *newBST(){
	BST* tree = (BST*)malloc(sizeof(BST));
    tree->root = NULL;
    return tree;
}

void deleteBST(BST *T){
    free(T);
}

void insert(BST *T, int target){
    T->root = insertValue(target, T->root);
}

Node *insertValue(int target, Node *current){
	if(current == NULL){
        Node* newNode = (Node*)malloc(sizeof(Node));
        newNode->value = target;
        newNode->left = NULL;
        newNode->right = NULL;
        return newNode;
    }

    if(target < current->value){
        current->left = insertValue(target, current->left);
    }
    else if(target > current->value){
        current->right = insertValue(target, current->right);
    }

    return current;
}

bool find(BST *T, int target){
	return findValue(target, T->root);
}

bool findValue(int target, Node *current){
	if(current == NULL){
		return false;
    }

	if(current->value == target){
		return true;
    }else if(target < current->value){
		return findValue(target, current->left);
    }else{
		return findValue(target, current->right);
    }
}

void deleteFromTree(BST *T, int target){
    T->root = deleteValue(target, T->root);
}

Node *deleteValue(int target, Node *current){
	if(current == NULL){
        return NULL;
    }

    if(current->value == target){
        return deleteNode(current);
    }
    
    if(current->value > target){
        current->left = deleteValue(target, current->left);
    }else{
        current->right = deleteValue(target, current->right);
    }

    return current;
}

Node *deleteNode(Node *current){
    if(current->left == NULL){
        return current->right;
    }
    if(current->right == NULL){
        return current->left;
    }
    
    int minVal = findMin(current->right);
    current->value = minVal;
    current->right = deleteValue(minVal, current->right);
    return current;
}

int min(BST *T){
	return findMin(T->root);
}

int findMin(Node *current){
	if(current->left == NULL){
        return current->value;
    }
    return findMin(current->left);
}

int height(BST *T){
	return nodeHeight(T->root);
}

int nodeHeight(Node *current){
	if(current == NULL){
        return -1;
    }

    int leftHeight = nodeHeight(current->left);
    int rightHeight = nodeHeight(current->right);

    if(leftHeight > rightHeight){
        return 1 + leftHeight;
    }else{
        return 1 + rightHeight;
    }
}

void inorder(BST *T){
    inorderWalker(T->root);
    printf("\n");
}

void inorderWalker(Node *current){
    if(current != NULL){
        inorderWalker(current->left);
        printf("%d ", current->value);
        inorderWalker(current->right);
    }
}

void preorder(BST *T){
    preorderWalker(T->root);
    printf("\n");
}

void preorderWalker(Node *current){
    if(current != NULL){
        printf("%d ", current->value);
        preorderWalker(current->left);
        preorderWalker(current->right);
    }
}

void postorder(BST *T){
    postorderWalker(T->root);
    printf("\n");
}

void postorderWalker(Node *current){
    if(current != NULL){
        postorderWalker(current->left);
        postorderWalker(current->right);
        printf("%d ", current->value);
    }
}