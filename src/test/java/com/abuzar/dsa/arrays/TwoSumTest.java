package com.abuzar.dsa.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    void findPairAtStarts()
    {
        assertArrayEquals(new int[]{0,1},TwoSum.bruteForce(new int[]{2, 7, 11, 15},9));
    }

    @Test
    void findPairAtMiddle()
    {
        assertArrayEquals(new int[]{1,2},TwoSum.bruteForce(new int[]{3,2,4},6));
    }

    @Test
    void handlesDuplicateValues()
    {
        assertArrayEquals(new int[]{0,1},TwoSum.bruteForce(new int[]{3,3},6));
    }

    @Test
    void handleNegativeNumbers()
    {
        assertArrayEquals(new int[]{0,2},TwoSum.bruteForce(new int[]{-3,4,3,90},0));
    }
}