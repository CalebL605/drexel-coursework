/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 10/11/2025
 @section Description

 This c++ file implements a classic textbook Merge Sort Algorithm.
 */

#include "mergesort.h"

void mergesort(int* A, int size){
    // Call the recursive merge sort section function
    msortSec(A, 0, size - 1);
}

void msortSec(int* A, int start, int stop){
    // If the section has one or no elements, it's already sorted
    if(start >= stop){
        return;
    }

    // Find the middle index
    int middle = start + (stop - start) / 2;
    // Recursively sort the left and right halves
    msortSec(A, start, middle);
    msortSec(A, middle + 1, stop);
    // Merge the sorted halves
    merge(A, start, middle, stop);
}

void merge(int* A, int start, int middle, int stop){
    // Create an auxiliary array to hold the values being merged
    int* Aux = new int[stop - start + 1];

    // Copy the relevant section of A into Aux
    for(int i = start; i <= stop; i++){
        Aux[i - start] = A[i];
    }

    // Get the adjusted indices for the auxiliary array
    int auxMiddle = middle - start;
    int auxStop = stop - start;

    // Initialize pointers for the left and right halves
    int i = 0;
    int j = auxMiddle + 1;

    // Merge the two halves back into A
    for(int k = start; k < stop + 1; k++){
        if(i > auxMiddle){
            A[k] = Aux[j++];
        } else if(j > auxStop){
            A[k] = Aux[i++];
        } else if(Aux[i] < Aux[j]){
            A[k] = Aux[i++];
        } else{
            A[k] = Aux[j++];
        }
    }

    // Clean up the auxiliary array
    delete[] Aux;
}