/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 10/11/2025
 @section Description

 This c++ file implements a threaded version of the Merge Sort Algorithm.
 */

#include "threadmerge.h"
#include "mergesort.h"
#include <thread>


void tmergesort(int* A, int size, int threadCount){
    // Use normal mergesort if thread count is 1 or size is smaller than thread count
    if(threadCount <= 1 || size < threadCount){
        mergesort(A, size);
        return;
    }

    // Call the recursive threaded merge sort section function
    tmsortSec(A, 0, size - 1, threadCount);
}

void tmsortSec(int* A, int start, int stop, int threadCount){
    // If the section has one or no elements, it's already sorted
    if(start >= stop){
        return;
    }

    // If there are no threads left to use, fall back to normal mergesort
    if(threadCount <= 1){
        mergesort(A + start, stop - start + 1);
        return;
    }

    // Find the middle index
    int middle = start + (stop - start) / 2;

    // Determine the number of threads to use for each half
    int leftThreads = threadCount / 2;
    int rightThreads = threadCount - leftThreads;

    // Create two threads to sort the left and right halves concurrently
    std::thread leftThread(tmsortSec, A, start, middle, leftThreads - 1);
    std::thread rightThread(tmsortSec, A, middle + 1, stop, rightThreads - 1);

    // Wait for both threads to finish
    leftThread.join();
    rightThread.join();

    // Merge the sorted halves
    merge(A, start, middle, stop);
}