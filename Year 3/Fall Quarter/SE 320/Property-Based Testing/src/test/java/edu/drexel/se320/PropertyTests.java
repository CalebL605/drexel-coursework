package edu.drexel.se320;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

// Hamcrest
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.lessThan;

// Core JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Jqwik
import net.jqwik.api.*;
import net.jqwik.api.constraints.*;
import net.jqwik.api.statistics.Statistics;


public class PropertyTests extends BinarySearchBase {

    @Provide
    public Arbitrary<Integer[]> sortedArrays() {
        return Arbitraries.integers().between(0, 100).list().ofMinSize(1).ofMaxSize(30)
            .map(list -> {Integer[] array = list.toArray(new Integer[0]);
                Arrays.sort(array);
                return array;
            });
    }

    @Example
    public void testEmptyArray() {
        Integer[] emptyArray = {};
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(emptyArray, 1); }
            );
        assertEquals("Array cannot be empty.", exception.getMessage());
    }

    @Example
    public void testNullArray() {
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(null, 1); }
        );
        assertEquals("Array cannot be null.", exception.getMessage());
    }

    @Property
    public void testNullElement(@ForAll("sortedArrays") Integer[] array) {
        Exception exception = assertThrows(IllegalArgumentException.class, 
            () -> { find(array, null); }
        );
        assertEquals("Element to be searched for cannot be null.", exception.getMessage());
    }

    @Property
    public void searchSingleElementArray(@ForAll int target) {
	    Integer[] array = {target};
	    assertEquals(0, find(array, target));
    }

    @Property(maxDiscardRatio = 50)
    public void searchMaxSizeArray(@ForAll("sortedArrays") Integer[] array) {
        Assume.that(array.length == 30);
	    int target = array[array.length - 1];
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Property
    public void middleElementShouldBeFound(@ForAll("sortedArrays") Integer[] array) {
        int target = array[array.length / 2];
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Property
    public void firstElementShouldBeFound(@ForAll("sortedArrays") Integer[] array) {
        int target = array[0];
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Property
    public void lastElementShouldBeFound(@ForAll("sortedArrays") Integer[] array) {
        int target = array[array.length - 1];
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Property
    public void searchElementIsPresent(@ForAll("sortedArrays") Integer[] array, @ForAll @IntRange(min = 0, max = 100) int target) {
        Assume.that(Arrays.asList(array).contains(target));
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Property
    public void searchElemenIsAbsent(@ForAll("sortedArrays") Integer[] array, @ForAll @IntRange(min = 101, max = 200) int target) {
        Exception exception = assertThrows(NoSuchElementException.class, 
            () -> find(array, target)
        );
        assertEquals("Element was not found in the array.", exception.getMessage());
    }

    @Property
    public void testArrayWithDuplicates(@ForAll @IntRange(min = 0, max = 100) int target) {
        Integer[] array = {target, target, target, target}; 
        assertThat(find(array, target), is(anyOf(lessThan(array.length))));
    }

    @Example
    public void testMinAndMaxIntegerValues() {
        Integer[] array = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        assertEquals(0, find(array, Integer.MIN_VALUE));
        assertEquals(2, find(array, Integer.MAX_VALUE));
    }

    @Property
    public void testTwoElementArray(@ForAll @IntRange(min = 0, max = 100) int target1, @ForAll @IntRange(min = 0, max = 100) int target2) {
        Integer[] array = { Math.min(target1, target2), Math.max(target1, target2) };
        assertThat(find(array, array[0]), is(0));
        assertThat(find(array, array[1]), anyOf(is(0), is(1)));
    }

    @Property
    public void testRandomElementToRandomArray(@ForAll("sortedArrays") Integer[] array, @ForAll int target) {
        boolean containsTarget = Arrays.asList(array).contains(target);
        if (containsTarget) {
            assertThat(find(array, target), is(anyOf(lessThan(array.length))));
        } else {
            Exception exception = assertThrows(NoSuchElementException.class, 
                () -> find(array, target)
            );
            assertEquals("Element was not found in the array.", exception.getMessage());
        }
    }

    @Property
    public void testUnsortedArrayUsuallyDoesNotWork(@ForAll @IntRange(min = 0, max = 100) @Size(min = 10, max = 30) List<Integer> list) {
        Integer[] unsortedArray = list.toArray(new Integer[0]);
        Integer target = unsortedArray[0];

        try {
            assertThat(find(unsortedArray, target), is(anyOf(lessThan(unsortedArray.length))));
            Statistics.collect("Success");
        } catch (NoSuchElementException e) {
            Exception exception = assertThrows(NoSuchElementException.class, 
                () -> find(unsortedArray, target)
            );
            assertEquals("Element was not found in the array.", exception.getMessage());
            Statistics.collect("Failure");
        }

        Statistics.coverage(
            coverage -> coverage.check("Success").percentage(p -> p < 30)
        );
    }
}