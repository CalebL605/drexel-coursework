package edu.drexel.se320;

import java.util.NoSuchElementException;

public class BinarySearch {

    // DO NOT MODIFY THIS SIGNATURE
    // This includes the protected modifier; the autograder currently relies
    // on a combination of overloading and visibility hacks to swap out your
    // code at runtime to test your test suite.
    protected static <T extends Comparable<T>> int binarySearchImplementation(T[] array, T elem) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        } else if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty.");
        } else if (elem == null) {
            throw new IllegalArgumentException("Element to be searched for cannot be null.");
        }

        int start = 0;
        int end = array.length - 1;

        while (start <= end) {
            int middle = start + (end - start) / 2;
            int comparison = array[middle].compareTo(elem);

            if (comparison == 0) {
                return middle; 
            } else if (comparison > 0) {
                end = middle - 1;
            } else {
                start = middle + 1;
            }
        }

        throw new NoSuchElementException("Element was not found in the array.");
    }

}
