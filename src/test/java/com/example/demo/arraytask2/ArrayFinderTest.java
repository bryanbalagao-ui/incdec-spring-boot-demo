package com.example.demo.arraytask2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ArrayFinderTest {

    @Test
    void testSubArrayFound() {
        int[] main = {4, 9, 3, 7, 8};
        int[] sub = {3, 7};

        assertEquals(2, ArrayFinder.findSubArray(main, sub));
    }

    @Test
    void testSubArrayNotFound() {
        int[] main = {1, 2, 3, 4};
        int[] sub = {3, 5};

        assertEquals(-1, ArrayFinder.findSubArray(main, sub));
    }

    @Test
    void testSubArrayAtStart() {
        int[] main = {1, 2, 3};
        int[] sub = {1, 2};

        assertEquals(0, ArrayFinder.findSubArray(main, sub));
    }

    @Test
    void testSubArrayAtEnd() {
        int[] main = {1, 2, 3, 4};
        int[] sub = {3, 4};

        assertEquals(2, ArrayFinder.findSubArray(main, sub));
    }

    @Test
    void testSubArrayLongerThanMain() {
        int[] main = {1, 2};
        int[] sub = {1, 2, 3};

        assertEquals(-1, ArrayFinder.findSubArray(main, sub));
    }
}
