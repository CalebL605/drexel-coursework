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

public class ClosedBoxTests extends BinarySearchBase {
    @Test
    public void testEmptyArrayAndValidElement() {
        Integer[] emptyArr = {};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(emptyArr, 1); }
            );
        assertEquals("Array cannot be empty.", exception.getMessage());
    }

    @Test
    public void testNullArrayandValidElement() {
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(null, 1); }
        );
        assertEquals("Array cannot be null.", exception.getMessage());
    }

    @Test
    public void testEmptyArrayAndNullElement() {
        Integer[] emptyArr = {};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(emptyArr, null); }
        );
        assertEquals("Array cannot be empty.", exception.getMessage());
    }

    @Test
    public void testNullArrayAndNullElement() {
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(null, null); }
        );
        assertEquals("Array cannot be null.", exception.getMessage());
    }

    @Test
    public void testNullElementAndSingleElementArray() {
        Integer[] arr = {1};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(arr, null); }
        );
        assertEquals("Element to be searched for cannot be null.", exception.getMessage());
    }

    @Test
    public void testNullElementAndMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(arr, null); }
        );
        assertEquals("Element to be searched for cannot be null.", exception.getMessage());
    }

    @Test
    public void testElementFoundInSingleElementArray() {
        Integer[] arr = {1};
        assertEquals(0, find(arr, 1));
    }

    @Test
    public void testElementFoundAtStartOfMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, find(arr, 1));
    }

    @Test
    public void testElementFoundBetweenStartAndMiddleOfMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        assertEquals(1, find(arr, 3));
    }

    @Test
    public void testElementFoundAtMiddleOfMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        assertEquals(2, find(arr, 5));
    }

    @Test
    public void testElementFoundBetweenMiddleAndEndOfMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        assertEquals(3, find(arr, 7));
    }

    @Test
    public void testElementFoundAtEndOfMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        assertEquals(4, find(arr, 9));
    }

    @Test
    public void testAllElementCanBeFoundInLargeEvenSizedArray() {
        Integer[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29, 31};
        assertEquals(0, find(arr, 1));
        assertEquals(1, find(arr,3));
        assertEquals(2, find(arr, 5));
        assertEquals(3, find(arr, 7));
        assertEquals(4, find(arr, 9));
        assertEquals(5, find(arr, 11));
        assertEquals(6, find(arr, 13));
        assertEquals(7, find(arr, 15));
        assertEquals(8, find(arr, 17));
        assertEquals(9, find(arr, 19));
        assertEquals(10, find(arr, 21));
        assertEquals(11, find(arr, 23));
        assertEquals(12, find(arr, 25));
        assertEquals(13, find(arr, 27));
        assertEquals(14, find(arr, 29));
        assertEquals(15, find(arr, 31));
    }

    @Test
    public void testAllElementCanBeFoundInLargeOddSizedArray() {
        Integer[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29};
        assertEquals(0, find(arr, 1));
        assertEquals(1, find(arr,3));
        assertEquals(2, find(arr, 5));
        assertEquals(3, find(arr, 7));
        assertEquals(4, find(arr, 9));
        assertEquals(5, find(arr, 11));
        assertEquals(6, find(arr, 13));
        assertEquals(7, find(arr, 15));
        assertEquals(8, find(arr, 17));
        assertEquals(9, find(arr, 19));
        assertEquals(10, find(arr, 21));
        assertEquals(11, find(arr, 23));
        assertEquals(12, find(arr, 25));
        assertEquals(13, find(arr, 27));
        assertEquals(14, find(arr, 29));
    }

    @Test
    public void testElementFoundInSuperLargeArray() {
        Integer[] arr = new Integer[10000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        assertEquals(9999, find(arr, 9999));
    }

    @Test
    public void testElementNotFoundInSingleElementArray() {
        Integer[] arr = {1};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 3); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testSmallerThanStartElementNotFoundInMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 0); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testBiggerThanEndElementNotFoundInMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 10); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testSmallElementNotFoundInMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 2); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testBigElementNotFoundInMultipleElementArray() {
        Integer[] arr = {1, 3, 5, 7, 9};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 8); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testDuplicateElementFoundInOnlyDuplicateElementArray() {
        Integer[] arr = {3, 3, 3, 3, 3};
        assertThat(find(arr, 3), anyOf(is(0), is(1), is(2), is(3), is(4)));
    }

    @Test
    public void testDuplicateElementFoundOnLeftOfMiddleDuplicateElementArray() {
        Integer[] arr = {3, 3, 5, 7, 9};
        assertThat(find(arr, 3), anyOf(is(0), is(1)));
    }

    @Test
    public void testDuplicateElementFoundOnRightOfMiddleDuplicateElementArray() {
        Integer[] arr = {1, 3, 5, 7, 7};
        assertThat(find(arr,7), anyOf(is(3), is(4)));
    }

    @Test
    public void testElementFoundWithRightOfMiddleBeingDuplicateElementArray() {
        Integer[] arr = {3, 3, 5, 7, 9};
        assertEquals(3, find(arr,7));
        assertEquals(4, find(arr,9));
    }

    @Test
    public void testElementFoundWithLeftOfMiddleBeingDuplicateElementArray() {
        Integer[] arr = {1, 3, 5, 7, 7};
        assertEquals(0, find(arr,1));
        assertEquals(1, find(arr,3));
    }

    @Test
    public void testElementFoundWithMultipleDuplicateElementArray() {
        Integer[] arr = {3, 3, 5, 7, 7};
        assertThat(find(arr,3), anyOf(is(0), is(1)));
        assertThat(find(arr,7), anyOf(is(3), is(4)));
    }

    @Test
    public void testMissingElementInDuplicateArray() {
        Integer[] arr = {1, 1, 1, 2, 2, 2, 3, 3, 3, 5, 5, 5};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 4); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testElementNotFoundInArrayOfIdenticalElements() {
        Integer[] arr = {5, 5, 5, 5, 5};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 3); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testBoundaryIntegerElementsInArray() {
        Integer[] arr = {Integer.MIN_VALUE, -1000000, 0, 1000000, Integer.MAX_VALUE};
        assertEquals(0, find(arr, Integer.MIN_VALUE));
        assertEquals(4, find(arr, Integer.MAX_VALUE));
    }

    @Test
    public void testNegativeElementsArray() {
        Integer[] arr = {-10, -5, 0, 5, 10};
        assertEquals(0, find(arr, -10));
        assertEquals(1, find(arr, -5));
        assertEquals(2, find(arr, 0));
    }

    @Test
    public void testNegativeElementFound() {
        Integer[] arr = {-9, -7, -5, -3, -1};
        assertEquals(3, find(arr, -3));
    }

    @Test
    public void testNegativeElementNotFound() {
        Integer[] arr = {-9, -7, -5, -3, -1};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, -6); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
}

    @Test
    public void testEndElementNotFoundOnReversedSortedArray() {
        Integer[] arr = {9, 7, 5, 3, 1};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 1); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testStartElementNotFoundOnReversedSortedArray() {
        Integer[] arr = {9, 7, 5, 3, 1};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 9); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testElementNotFoundOnUnsortedArray() {
        Integer[] arr = {9, 3, 5, 7, 1};
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> { find(arr, 1); }
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Test
    public void testElementLuckyFoundOnUnsortedArray() {
        Integer[] arr = {3, 9, 5, 7, 1};
        assertEquals(0, find(arr, 3));
        assertEquals(3, find(arr, 7));
    }
}