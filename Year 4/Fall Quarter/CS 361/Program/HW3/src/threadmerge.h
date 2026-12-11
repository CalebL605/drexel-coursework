/**
 @file
 @author Caleb Liang <cjl356@drexel.edu>
 @date 10/11/2025
 @section Description
 
 This file describes the threaded merge sort. Threads are used to speed up the classic merge sort.
 Edited by Caleb Liang to add a helper function tmsortSec to handle the recursive threading.
 */

//--You may add to this file, but you may not change the templates provided--
#ifndef _THREAD_MERGE_H_
#define _THREAD_MERGE_H_

/**
 Merge Sort array in place using maximum number of threads provided. If number of elements is smaller than number of threads, extraneous threads are not spanned.
 @param A is the array to sort
 @param size is the number of elements in the array
 @param threadCount is the maximum number of threads to use when sorting.
 
 */
void tmergesort(int* A, int size, int threadCount);

/**
 Thread Merge Sort array values between index start and stop
 @param A is the array to sort
 @param start is the first index to sort
 @param stop is the last index to sort
 @param threadCount is the maximum number of threads to use when sorting.
 */
void tmsortSec(int* A, int start, int stop, int threadCount);

#endif
