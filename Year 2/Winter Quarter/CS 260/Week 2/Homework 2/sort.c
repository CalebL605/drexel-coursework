/**
	@file
	@author Caleb Liang <cjl356@drexel.edu>
	@date January 16, 2024
	@section DESCRIPTION

	This file contains the implementation 
    of 4 sorting algorithms.
 */

#include "sort.h"
#include "stdio.h"
#include "stdlib.h"

void bubbleSort(int *A, int size){
    for(int i = 0; i < size; i++){
        for(int j = 0; j < size - i - 1; j++){
            if(A[j] > A[j + 1]){
                int temp = A[j];
                A[j] = A[j + 1];
                A[j + 1] = temp;
            }
        }
    }
}

void insertSort(int *A, int size){
    for(int i = 1; i < size; i++){
        int temp = A[i];
        for(int j = i - 1; j >= 0; j--){
            if(temp < A[j]){
                A[j + 1] = A[j];
                A[j] = temp;
            }
        }
    }
}

void mergeSort(int *A, int size){
    msort(A, 0, size);
}

void msort(int *A, int start, int stop){
    if (start < stop - 1){
        int middle = (start + stop) / 2;
        msort(A, start, middle);
        msort(A, middle, stop);
        merge(A, start, middle, stop);
    }
}

void merge(int *A, int start, int middle, int stop){
    int n1 = middle - start;
    int n2 = stop - middle;

    int L[n1];
    int R[n2];

    for(int i = 0; i < n1; i++){
        L[i] = A[start + i];
    }
    
    for(int j = 0; j < n2; j++){
        R[j] = A[middle + j];
    }

    int i = 0;
    int j = 0;
    int k = start;

    while(i < n1 && j < n2){
        if(L[i] <= R[j]){
            A[k] = L[i];
            i++;
        }else{
            A[k] = R[j];
            j++;
        }
        k++;
    }

    while(i < n1){
        A[k] = L[i];
        i++;
        k++;
    }

    while(j < n2){
        A[k] = R[j];
        j++;
        k++;
    }
}

void quickSort(int *A, int size){
    qusort(A, 0, size);
}

void qusort(int *A, int start, int stop){
    if(start < stop){
        int pivot = partition(A, start, stop);
        qusort(A, start, pivot);
        qusort(A, pivot + 1, stop);
    }
}

int partition(int *A, int start, int stop){
    int pivot = rand() % (stop - start) + start;
    int pos = start;
    int temp;

    for(int i = start; i < stop; i++){
        if(A[i] < A[pivot]){
            temp = A[i];
            A[i] = A[pos];
            A[pos] = temp;
            pos++;

             if(pos > pivot){
                pivot = i;
            }
        }
    }

    temp = A[pivot];
    A[pivot] = A[pos];
    A[pos] = temp;

    return pos;
}