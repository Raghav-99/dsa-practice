package io.practice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class HeapSortTest {

    @ParameterizedTest
    @MethodSource("heapSortTestCases")
    void shouldSortList(List<Integer> input, List<Integer> expected) {
        List<Integer> actual = new ArrayList<>(input);

        heapsort(actual);

        assertEquals(expected, actual);
    }

    static Stream<Arguments> heapSortTestCases() {
        return Stream.of(
            // Empty list
            Arguments.of(
                List.of(),
                List.of()
            ),

            // Single element
            Arguments.of(
                List.of(10),
                List.of(10)
            ),

            // Two elements: unsorted
            Arguments.of(
                List.of(20, 10),
                List.of(10, 20)
            ),

            // Two elements: already sorted
            Arguments.of(
                List.of(10, 20),
                List.of(10, 20)
            ),

            // Already sorted
            Arguments.of(
                List.of(1, 2, 3, 4, 5),
                List.of(1, 2, 3, 4, 5)
            ),

            // Reverse sorted
            Arguments.of(
                List.of(5, 4, 3, 2, 1),
                List.of(1, 2, 3, 4, 5)
            ),

            // Duplicates
            Arguments.of(
                List.of(4, 2, 4, 1, 2, 4),
                List.of(1, 2, 2, 4, 4, 4)
            ),

            // All elements equal
            Arguments.of(
                List.of(7, 7, 7, 7),
                List.of(7, 7, 7, 7)
            ),

            // Negative values
            Arguments.of(
                List.of(-3, -8, -1, -5, -2),
                List.of(-8, -5, -3, -2, -1)
            ),

            // Negative, positive and zero
            Arguments.of(
                List.of(0, -10, 5, -3, 8, 0, 2),
                List.of(-10, -3, 0, 0, 2, 5, 8)
            ),

            // Integer boundaries
            Arguments.of(
                List.of(Integer.MAX_VALUE, 0, Integer.MIN_VALUE),
                List.of(Integer.MIN_VALUE, 0, Integer.MAX_VALUE)
            ),

            // Previously generated 15-node array
            Arguments.of(
                List.of(42, 17, 63, 8, 91, 24, 55, 3, 76, 31, 68, 12, 47, 89, 20),
                List.of(3, 8, 12, 17, 20, 24, 31, 42, 47, 55, 63, 68, 76, 89, 91)
            )
        );
    }

    private static void heapsort(List<Integer> arr) {
        MaxHeap.heapsort(arr);
    }
}
