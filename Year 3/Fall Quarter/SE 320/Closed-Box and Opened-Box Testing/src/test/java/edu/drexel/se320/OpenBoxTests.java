package edu.drexel.se320;

// Hamcrest
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.anyOf;

// Core JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

public class OpenBoxTests extends BinarySearchBase {
    @Test
    public void testEmptyArrayException() {
        Integer[] emptyArr = {};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(emptyArr, 1); }
            );
        assertEquals("Array cannot be empty.", exception.getMessage());
    }

    @Test
    public void testNullArrayException() {
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(null, 1); }
        );
        assertEquals("Array cannot be null.", exception.getMessage());
    }

    @Test
    public void testNullElementException() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(arr, null); }
        );
        assertEquals("Element to be searched for cannot be null.", exception.getMessage());
    }

    @Test
    public void testElementFound() {
        Integer[] arr = {1, 2, 3, 4, 5, 6, 7, 7, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        assertThat(find(arr,7), anyOf(is(6), is(7), is(8)));
    }

    @Test
    public void testElementNotFound() {
        Integer[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 19, 20};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 14); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }
}

