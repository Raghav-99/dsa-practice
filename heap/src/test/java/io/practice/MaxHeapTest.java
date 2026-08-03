package io.practice;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class MaxHeapTest {

    private static void assertValidMaxHeap(List<Integer> heap) {
        for (int parent = 0; parent < heap.size() / 2; parent++) {
            int left = 2 * parent + 1;
            int right = 2 * parent + 2;

            if (left < heap.size()) {
                assertTrue(
                    heap.get(parent) >= heap.get(left),
                    "Parent at index " + parent
                        + " is smaller than left child at index " + left
                        + ". Heap: " + heap
                );
            }

            if (right < heap.size()) {
                assertTrue(
                    heap.get(parent) >= heap.get(right),
                    "Parent at index " + parent
                        + " is smaller than right child at index " + right
                        + ". Heap: " + heap
                );
            }
        }
    }

    private static void assertSameElements(
        List<Integer> expected,
        List<Integer> actual
    ) {
        List<Integer> expectedSorted = new ArrayList<>(expected);
        List<Integer> actualSorted = new ArrayList<>(actual);

        expectedSorted.sort(Integer::compareTo);
        actualSorted.sort(Integer::compareTo);

        assertEquals(expectedSorted, actualSorted);
    }

    @Nested
    @DisplayName("validMaxHeap")
    class ValidationTests {

        @Test
        void emptyListIsValidHeap() {
            List<Integer> heap = new ArrayList<>();

            assertTrue(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }

        @Test
        void singleElementIsValidHeap() {
            List<Integer> heap = new ArrayList<>(List.of(10));

            assertTrue(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }

        @Test
        void validHeapIsAccepted() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 50, 90, 20, 40, 80, 85)
            );

            assertTrue(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }

        @Test
        void leftChildViolationIsRejected() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 50, 90, 60, 40, 80, 85)
            );

            assertFalse(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }

        @Test
        void rightChildViolationIsRejected() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 50, 90, 20, 60, 80, 85)
            );

            assertFalse(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }

        @Test
        void duplicateValuesAreValid() {
            List<Integer> heap = new ArrayList<>(
                List.of(10, 10, 10, 5, 10, 3, 10)
            );

            assertTrue(
                MaxHeap.validMaxHeap(
                    heap,
                    new LinkedList<>(List.of(0))
                )
            );
        }
    }

    @Nested
    @DisplayName("siftUp")
    class SiftUpTests {

        @Test
        void valueMovesFromLeafToRoot() {
            List<Integer> heap = new ArrayList<>(
                List.of(90, 70, 80, 40, 60, 50, 65, 100)
            );

            MaxHeap.siftUp(heap, heap.size() - 1);

            assertEquals(
                List.of(100, 90, 80, 70, 60, 50, 65, 40),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void valueMovesUpOneLevel() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 70, 90, 40, 80)
            );

            MaxHeap.siftUp(heap, 4);

            assertEquals(
                List.of(100, 80, 90, 40, 70),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void correctlyPositionedValueDoesNotMove() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.siftUp(heap, 4);

            assertEquals(before, heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void siftingRootDoesNothing() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.siftUp(heap, 0);

            assertEquals(before, heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void negativeValuesCanSiftUp() {
            List<Integer> heap = new ArrayList<>(
                List.of(-10, -30, -20, -40, -50, -5)
            );

            MaxHeap.siftUp(heap, 5);

            assertEquals(-5, heap.get(0));
            assertValidMaxHeap(heap);
        }
    }

    @Nested
    @DisplayName("siftDown")
    class SiftDownTests {

        @Test
        void rootMovesDownMultipleLevels() {
            List<Integer> heap = new ArrayList<>(
                List.of(10, 90, 80, 70, 60, 50, 40)
            );

            MaxHeap.siftDown(heap, 0);

            assertEquals(
                List.of(90, 70, 80, 10, 60, 50, 40),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void largerLeftChildIsSelected() {
            List<Integer> heap = new ArrayList<>(
                List.of(10, 90, 80)
            );

            MaxHeap.siftDown(heap, 0);

            assertEquals(List.of(90, 10, 80), heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void largerRightChildIsSelected() {
            List<Integer> heap = new ArrayList<>(
                List.of(10, 80, 90)
            );

            MaxHeap.siftDown(heap, 0);

            assertEquals(List.of(90, 80, 10), heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void nodeWithOnlyLeftChildIsRepaired() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 10, 90, 50)
            );

            MaxHeap.siftDown(heap, 1);

            assertEquals(
                List.of(100, 50, 90, 10),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void validNodeDoesNotMove() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70, 60, 50)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.siftDown(heap, 0);

            assertEquals(before, heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void siftingLeafDoesNothing() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70, 60, 50)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.siftDown(heap, 6);

            assertEquals(before, heap);
            assertValidMaxHeap(heap);
        }
    }

    @Nested
    @DisplayName("insert")
    class InsertTests {

        @Test
        void insertIntoEmptyHeap() {
            List<Integer> heap = new ArrayList<>();

            MaxHeap.insert(heap, 50);

            assertEquals(List.of(50), heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void insertedValueBecomesRoot() {
            List<Integer> heap = new ArrayList<>(
                List.of(90, 70, 80, 40, 60, 50, 65)
            );

            MaxHeap.insert(heap, 100);

            assertEquals(
                List.of(100, 90, 80, 70, 60, 50, 65, 40),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void insertedValueRemainsLeaf() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70, 60, 50)
            );

            MaxHeap.insert(heap, 20);

            assertEquals(
                List.of(100, 80, 90, 40, 70, 60, 50, 20),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void insertDuplicateMaximum() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90)
            );

            MaxHeap.insert(heap, 100);

            long maximumCount = heap.stream()
                .filter(value -> value == 100)
                .count();

            assertEquals(4, heap.size());
            assertEquals(2, maximumCount);
            assertValidMaxHeap(heap);
        }

        @Test
        void insertNegativeValue() {
            List<Integer> heap = new ArrayList<>(
                List.of(-10, -30, -20, -40, -50)
            );

            MaxHeap.insert(heap, -5);

            assertEquals(-5, heap.get(0));
            assertEquals(6, heap.size());
            assertValidMaxHeap(heap);
        }

        @Test
        void multipleInsertionsPreserveHeapProperty() {
            List<Integer> heap = new ArrayList<>();

            List<Integer> values = List.of(
                40, 10, 90, 30, 80,
                20, 100, 70, 60, 50
            );

            for (int value : values) {
                MaxHeap.insert(heap, value);
                assertValidMaxHeap(heap);
            }

            assertEquals(100, heap.get(0));
            assertSameElements(values, heap);
        }
    }

    @Nested
    @DisplayName("buildHeap")
    class BuildHeapTests {

        @Test
        void buildMaxHeapFromUnsortedList() {
            List<Integer> input = List.of(
                10, 40, 30, 80, 20, 90, 50
            );

            List<Integer> heap = new ArrayList<>(input);

            MaxHeap.buildMaxHeap(heap);

            assertValidMaxHeap(heap);
            assertSameElements(input, heap);
            assertEquals(90, heap.get(0));
        }

        @Test
        void buildMaxHeapFromAscendingList() {
            List<Integer> input = List.of(
                1, 2, 3, 4, 5, 6, 7, 8, 9
            );

            List<Integer> heap = new ArrayList<>(input);

            MaxHeap.buildMaxHeap(heap);

            assertValidMaxHeap(heap);
            assertSameElements(input, heap);
            assertEquals(9, heap.get(0));
        }

        @Test
        void buildMaxHeapFromDescendingList() {
            List<Integer> input = List.of(
                9, 8, 7, 6, 5, 4, 3, 2, 1
            );

            List<Integer> heap = new ArrayList<>(input);
            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.buildMaxHeap(heap);

            assertEquals(before, heap);
            assertValidMaxHeap(heap);
        }

        @Test
        void buildMaxHeapWithDuplicates() {
            List<Integer> input = List.of(
                5, 10, 5, 10, 3, 10, 3, 5
            );

            List<Integer> heap = new ArrayList<>(input);

            MaxHeap.buildMaxHeap(heap);

            assertValidMaxHeap(heap);
            assertSameElements(input, heap);
            assertEquals(10, heap.get(0));
        }

        @Test
        void buildMaxHeapWithNegativeValues() {
            List<Integer> input = List.of(
                -50, -10, -30, -20, -60, -5
            );

            List<Integer> heap = new ArrayList<>(input);

            MaxHeap.buildMaxHeap(heap);

            assertValidMaxHeap(heap);
            assertSameElements(input, heap);
            assertEquals(-5, heap.get(0));
        }

        @Test
        void buildEmptyHeap() {
            List<Integer> heap = new ArrayList<>();

            assertDoesNotThrow(() -> MaxHeap.buildMaxHeap(heap));
            assertTrue(heap.isEmpty());
        }

        @Test
        void buildSingleElementHeap() {
            List<Integer> heap = new ArrayList<>(List.of(42));

            MaxHeap.buildMaxHeap(heap);

            assertEquals(List.of(42), heap);
            assertValidMaxHeap(heap);
        }
    }

    @Nested
    @DisplayName("remove")
    class RemoveTests {

        @Test
        void removeRootRepairsDownward() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70, 60, 50)
            );

            MaxHeap.remove(heap, 0);

            assertEquals(6, heap.size());
            assertFalse(heap.contains(100));
            assertEquals(90, heap.get(0));
            assertValidMaxHeap(heap);
        }

        @Test
        void arbitraryRemovalRequiresSiftDown() {
            List<Integer> heap = new ArrayList<>(
                List.of(
                    100, 90, 95, 80, 85, 70,
                    60, 50, 40, 82, 81, 65
                )
            );

            MaxHeap.remove(heap, 1);

            assertEquals(11, heap.size());
            assertFalse(heap.contains(90));
            assertValidMaxHeap(heap);
        }

        @Test
        void arbitraryRemovalRequiresSiftUp() {
            List<Integer> heap = new ArrayList<>(
                List.of(
                    100, 40, 90, 10, 30, 80,
                    85, 5, 8, 20, 25, 70
                )
            );

            MaxHeap.remove(heap, 8);

            assertEquals(11, heap.size());
            assertFalse(heap.contains(8));
            assertValidMaxHeap(heap);
        }

        @Test
        void removeLeaf() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90, 40, 70, 60, 50)
            );

            MaxHeap.remove(heap, 6);

            assertEquals(
                List.of(100, 80, 90, 40, 70, 60),
                heap
            );

            assertValidMaxHeap(heap);
        }

        @Test
        void removeOnlyElement() {
            List<Integer> heap = new ArrayList<>(List.of(100));

            MaxHeap.remove(heap, 0);

            assertTrue(heap.isEmpty());
        }

        @Test
        void negativeIndexLeavesHeapUnchanged() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.remove(heap, -1);

            assertEquals(before, heap);
        }

        @Test
        void indexEqualToSizeLeavesHeapUnchanged() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.remove(heap, heap.size());

            assertEquals(before, heap);
        }

        @Test
        void indexGreaterThanSizeLeavesHeapUnchanged() {
            List<Integer> heap = new ArrayList<>(
                List.of(100, 80, 90)
            );

            List<Integer> before = new ArrayList<>(heap);

            MaxHeap.remove(heap, 20);

            assertEquals(before, heap);
        }

        @Test
        void repeatedRootRemovalsPreserveHeapProperty() {
            List<Integer> heap = new ArrayList<>(
                List.of(
                    100, 90, 95, 80, 85, 70,
                    60, 50, 40, 30, 20, 10
                )
            );

            while (!heap.isEmpty()) {
                MaxHeap.remove(heap, 0);
                assertValidMaxHeap(heap);
            }

            assertTrue(heap.isEmpty());
        }
    }

    @Nested
    @DisplayName("combined operations")
    class CombinedOperationTests {

        @Test
        void buildInsertAndRemovePreserveHeap() {
            List<Integer> original = List.of(
                20, 50, 10, 90, 30, 70, 40
            );

            List<Integer> heap = new ArrayList<>(original);

            MaxHeap.buildMaxHeap(heap);
            assertValidMaxHeap(heap);

            MaxHeap.insert(heap, 100);
            assertValidMaxHeap(heap);
            assertTrue(heap.contains(100));

            int removedValue = heap.get(3);

            MaxHeap.remove(heap, 3);

            assertValidMaxHeap(heap);
            assertFalse(heap.contains(removedValue));
            assertEquals(original.size(), heap.size());
        }

        @Test
        void largeOperationSequencePreservesHeap() {
            List<Integer> heap = new ArrayList<>();

            List<Integer> values = List.of(
                45, 12, 78, 3, 99, 31, 67,
                82, 15, 56, 100, 1, 40
            );

            for (int value : values) {
                MaxHeap.insert(heap, value);
                assertValidMaxHeap(heap);
            }

            MaxHeap.remove(heap, 0);
            assertValidMaxHeap(heap);

            MaxHeap.remove(heap, 4);
            assertValidMaxHeap(heap);

            MaxHeap.remove(heap, heap.size() - 1);
            assertValidMaxHeap(heap);

            MaxHeap.insert(heap, 150);
            assertValidMaxHeap(heap);

            assertEquals(150, heap.get(0));
        }
    }
}
