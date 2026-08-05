package io.practice.binarysearch;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FindInsertionIndexInSortedArrayTest {

    private final FindInsertionIndexInSortedArray solution =
        new FindInsertionIndexInSortedArray();

    @ParameterizedTest(
        name = "target={1}, expectedIndex={2}"
    )
    @MethodSource("insertionIndexCases")
    @DisplayName("Returns first index containing a value greater than target")
    void findCorrectInsertionIndex(
        int[] arr,
        int target,
        int expectedIndex
    ) {
        int actualIndex = solution.findIndex(arr, target);

        assertEquals(expectedIndex, actualIndex);
    }

    static Stream<Arguments> insertionIndexCases() {
        return Stream.of(

            // Single-element array

            Arguments.of(
                new int[]{10},
                5,
                0
            ),

            Arguments.of(
                new int[]{10},
                10,
                1
            ),

            Arguments.of(
                new int[]{10},
                15,
                1
            ),

            // Two-element boundary cases

            Arguments.of(
                new int[]{10, 20},
                5,
                0
            ),

            Arguments.of(
                new int[]{10, 20},
                10,
                1
            ),

            Arguments.of(
                new int[]{10, 20},
                15,
                1
            ),

            Arguments.of(
                new int[]{10, 20},
                20,
                2
            ),

            Arguments.of(
                new int[]{10, 20},
                25,
                2
            ),

            // Normal positive values

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                5,
                0
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                10,
                1
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                20,
                2
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                25,
                2
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                30,
                3
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                35,
                3
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                50,
                5
            ),

            Arguments.of(
                new int[]{10, 20, 30, 40, 50},
                60,
                5
            ),

            // Negative, zero and positive values

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -60,
                0
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -50,
                1
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -40,
                1
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -30,
                2
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -10,
                3
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                -5,
                3
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                0,
                4
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                10,
                4
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                40,
                6
            ),

            Arguments.of(
                new int[]{-50, -30, -10, 0, 20, 40},
                50,
                6
            ),

            // Entire array negative

            Arguments.of(
                new int[]{-5, -3, -1},
                -10,
                0
            ),

            Arguments.of(
                new int[]{-5, -3, -1},
                -5,
                1
            ),

            Arguments.of(
                new int[]{-5, -3, -1},
                -4,
                1
            ),

            Arguments.of(
                new int[]{-5, -3, -1},
                -1,
                3
            ),

            Arguments.of(
                new int[]{-5, -3, -1},
                0,
                3
            ),

            // Duplicate values

            Arguments.of(
                new int[]{10, 10, 10, 10},
                5,
                0
            ),

            Arguments.of(
                new int[]{10, 10, 10, 10},
                10,
                4
            ),

            Arguments.of(
                new int[]{10, 10, 10, 10},
                15,
                4
            ),

            Arguments.of(
                new int[]{5, 10, 10, 10, 20},
                5,
                1
            ),

            Arguments.of(
                new int[]{5, 10, 10, 10, 20},
                10,
                4
            ),

            Arguments.of(
                new int[]{5, 10, 10, 10, 20},
                15,
                4
            ),

            Arguments.of(
                new int[]{5, 10, 10, 10, 20},
                20,
                5
            ),

            Arguments.of(
                new int[]{5, 5, 10, 10, 15, 15},
                5,
                2
            ),

            Arguments.of(
                new int[]{5, 5, 10, 10, 15, 15},
                10,
                4
            ),

            Arguments.of(
                new int[]{5, 5, 10, 10, 15, 15},
                15,
                6
            ),

            // Duplicate zero values

            Arguments.of(
                new int[]{0, 0, 0},
                -1,
                0
            ),

            Arguments.of(
                new int[]{0, 0, 0},
                0,
                3
            ),

            Arguments.of(
                new int[]{0, 0, 0},
                1,
                3
            ),

            // Duplicate negative values

            Arguments.of(
                new int[]{-10, -10, -5, -5, 0, 0},
                -11,
                0
            ),

            Arguments.of(
                new int[]{-10, -10, -5, -5, 0, 0},
                -10,
                2
            ),

            Arguments.of(
                new int[]{-10, -10, -5, -5, 0, 0},
                -7,
                2
            ),

            Arguments.of(
                new int[]{-10, -10, -5, -5, 0, 0},
                -5,
                4
            ),

            Arguments.of(
                new int[]{-10, -10, -5, -5, 0, 0},
                0,
                6
            ),

            // Integer boundaries

            Arguments.of(
                new int[]{
                    Integer.MIN_VALUE,
                    0,
                    Integer.MAX_VALUE
                },
                Integer.MIN_VALUE,
                1
            ),

            Arguments.of(
                new int[]{
                    Integer.MIN_VALUE,
                    0,
                    Integer.MAX_VALUE
                },
                -1,
                1
            ),

            Arguments.of(
                new int[]{
                    Integer.MIN_VALUE,
                    0,
                    Integer.MAX_VALUE
                },
                0,
                2
            ),

            Arguments.of(
                new int[]{
                    Integer.MIN_VALUE,
                    0,
                    Integer.MAX_VALUE
                },
                1,
                2
            ),

            Arguments.of(
                new int[]{
                    Integer.MIN_VALUE,
                    0,
                    Integer.MAX_VALUE
                },
                Integer.MAX_VALUE,
                3
            )
        );
    }

    @Test
    @DisplayName("Works on a practically large array")
    void largeArrayReturnsCorrectIndex() {
        int[] arr = new int[1_000_000];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i * 2;
        }

        assertEquals(
            0,
            solution.findIndex(arr, -1)
        );

        assertEquals(
            1,
            solution.findIndex(arr, 0)
        );

        assertEquals(
            500_000,
            solution.findIndex(arr, 999_999)
        );

        assertEquals(
            500_001,
            solution.findIndex(arr, 1_000_000)
        );

        assertEquals(
            arr.length,
            solution.findIndex(arr, 2_000_000)
        );
    }

    @Test
    @DisplayName("Does not modify the input array")
    void findIndexDoesNotModifyInputArray() {
        int[] arr = {5, 10, 10, 10, 20};
        int[] original = arr.clone();

        solution.findIndex(arr, 10);

        assertArrayEquals(original, arr);
    }
}
