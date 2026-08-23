package io.practice.sieveoferastosthenes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SieveOfErastosthenesTest {

    @Test
    void nLessThanTwo_shouldReturnEmptyList() {
        assertEquals(List.of(), SieveOfErastosthenes.solve(-10));
        assertEquals(List.of(), SieveOfErastosthenes.solve(-1));
        assertEquals(List.of(), SieveOfErastosthenes.solve(0));
        assertEquals(List.of(), SieveOfErastosthenes.solve(1));
    }

    @Test
    void nEqualsTwo_shouldReturnTwo() {
        assertEquals(List.of(2), SieveOfErastosthenes.solve(2));
    }

    @Test
    void nEqualsThree_shouldReturnTwoAndThree() {
        assertEquals(List.of(2, 3), SieveOfErastosthenes.solve(3));
    }

    @Test
    void smallCompositeNumbers_shouldReturnCorrectPrimes() {
        assertEquals(List.of(2, 3, 5), SieveOfErastosthenes.solve(5));
        assertEquals(List.of(2, 3, 5, 7), SieveOfErastosthenes.solve(10));
    }

    @Test
    void primeBoundary_shouldIncludeNWhenNIsPrime() {
        assertEquals(List.of(2, 3, 5, 7, 11), SieveOfErastosthenes.solve(11));
        assertEquals(
                List.of(2, 3, 5, 7, 11, 13),
                SieveOfErastosthenes.solve(13)
        );
    }

    @Test
    void compositeBoundary_shouldNotIncludeNWhenNIsComposite() {
        assertEquals(List.of(2, 3, 5, 7, 11, 13), SieveOfErastosthenes.solve(14));
        assertEquals(List.of(2, 3, 5, 7, 11, 13), SieveOfErastosthenes.solve(15));
    }

    @Test
    void perfectSquares_shouldNotBeIncludedUnlessPrime() {
        assertEquals(
                List.of(2, 3, 5, 7, 11, 13, 17, 19),
                SieveOfErastosthenes.solve(20)
        );
    }

    @Test
    void rangeWithManyComposites_shouldReturnOnlyPrimes() {
        assertEquals(
                List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29),
                SieveOfErastosthenes.solve(30)
        );
    }

    @Test
    void largerInput_shouldReturnCorrectPrimes() {
        assertEquals(
                List.of(
                        2, 3, 5, 7, 11, 13, 17, 19,
                        23, 29, 31, 37, 41, 43, 47,
                        53, 59, 61, 67, 71, 73, 79, 83,
                        89, 97
                ),
                SieveOfErastosthenes.solve(100)
        );
    }

    @Test
    void inputWithOnlyOnePrime_shouldReturnThatPrime() {
        assertEquals(List.of(2), SieveOfErastosthenes.solve(2));
    }

    @Test
    void consecutiveInputs_shouldNotShareState() {
        assertEquals(List.of(2, 3, 5), SieveOfErastosthenes.solve(5));

        assertEquals(
                List.of(2, 3, 5, 7),
                SieveOfErastosthenes.solve(7)
        );

        assertEquals(List.of(2, 3), SieveOfErastosthenes.solve(3));
    }
}
