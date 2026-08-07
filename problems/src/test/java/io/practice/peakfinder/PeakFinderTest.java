package io.practice.peakfinder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PeakFinderTest {

    @ParameterizedTest
    @MethodSource("peakCases")
    void shouldReturnAnyValidLinearPeakIndex(int[] arr, Set<Integer> expectedIndices) {
        int actualIndex = PeakFinder.peakFinder(arr);
        assertTrue(
        expectedIndices.contains(actualIndex),
        "Expected one of " + expectedIndices
        + " but returned " + actualIndex
        );
    }

    @ParameterizedTest
    @MethodSource("peakCases")
    void shouldReturnAnyValidLogarithmicPeakIndex(int[] arr, Set<Integer> expectedIndices) {
        int actualIndex = PeakFinder.logarithmicPeakFinder(arr);    
        assertTrue(
        expectedIndices.contains(actualIndex),
        "Expected one of " + expectedIndices
        + " but returned " + actualIndex
        );
    }

    static Stream<Arguments> peakCases() {
        return Stream.of(
            // Single element
            Arguments.of(
                new int[]{10},
                Set.of(0)
            ),

            // Two elements
            Arguments.of(
                new int[]{10, 20},
                Set.of(1)
            ),
            Arguments.of(
                new int[]{20, 10},
                Set.of(0)
            ),
            Arguments.of(
                new int[]{10, 10},
                Set.of(0, 1)
            ),

            // Boundary peaks
            Arguments.of(
                new int[]{5, 3, 1},
                Set.of(0)
            ),
            Arguments.of(
                new int[]{1, 3, 5},
                Set.of(2)
            ),

            // Interior peak
            Arguments.of(
                new int[]{1, 5, 2},
                Set.of(1)
            ),
            Arguments.of(
                new int[]{1, 3, 7, 4, 2},
                Set.of(2)
            ),

            // Multiple peaks
            Arguments.of(
                new int[]{1, 5, 2, 6, 3},
                Set.of(1, 3)
            ),
            Arguments.of(
                new int[]{1, 4, 2, 7, 3, 8, 1},
                Set.of(1, 3, 5)
            ),

            // Plateaus are valid peaks with >=
            Arguments.of(
                new int[]{1, 2, 2, 1},
                Set.of(1, 2)
            ),
            Arguments.of(
                new int[]{1, 2, 2, 2, 1},
                Set.of(1, 2, 3)
            ),
            Arguments.of(
                new int[]{1, 3, 3, 3, 2},
                Set.of(1, 2, 3)
            ),

            // Every index is a peak
            Arguments.of(
                new int[]{4, 4, 4, 4},
                Set.of(0, 1, 2, 3)
            ),

            // Boundary equality
            Arguments.of(
                new int[]{4, 4, 6, 2},
                Set.of(0, 2)
            ),
            Arguments.of(
                new int[]{1, 6, 4, 4},
                Set.of(1, 3)
            ),

            // Both boundaries are peaks
            Arguments.of(
                new int[]{5, 1, 5},
                Set.of(0, 2)
            ),

            // Negative values
            Arguments.of(
                new int[]{-10, -3, -7},
                Set.of(1)
            ),
            Arguments.of(
                new int[]{-1, -5, -10},
                Set.of(0)
            ),
            Arguments.of(
                new int[]{-10, -5, -1},
                Set.of(2)
            )
        );
    }

    @Test
    void emptyArrayShouldReturnMinusOne() {
        assertEquals(-1, PeakFinder.peakFinder(new int[]{}));
        assertEquals(-1, PeakFinder.logarithmicPeakFinder(new int[]{}));
    }
}
