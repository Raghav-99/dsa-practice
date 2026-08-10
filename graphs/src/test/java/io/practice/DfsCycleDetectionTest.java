package io.practice;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class DfsCycleDetectionTest {

    @Test
    void testConnectedGraphWithCycle() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(2),
            List.of(0, 3),
            List.of(4),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testConnectedGraphWithoutCycle() {
        List<List<Integer>> graph = List.of(
            List.of(1, 2),
            List.of(3),
            List.of(3),
            List.of(4),
            List.of()
        );

        assertFalse(DfsCycleDetection.solve(graph));
    }

    @Test
    void testConnectedGraphWithSelfCycle() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(2),
            List.of(2, 3),
            List.of(4),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testConnectedGraphWithCycleAtEnd() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(2),
            List.of(3),
            List.of(4),
            List.of(2)
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testSingleNodeWithoutCycle() {
        List<List<Integer>> graph = List.of(
            List.of()
        );

        assertFalse(DfsCycleDetection.solve(graph));
    }

    @Test
    void testSingleNodeWithSelfCycle() {
        List<List<Integer>> graph = List.of(
            List.of(0)
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithCycleInOneComponent() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(),
            List.of(3),
            List.of(4),
            List.of(2)
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithoutCycle() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(),
            List.of(3),
            List.of(),
            List.of()
        );

        assertFalse(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithCycleOutsideFirstComponent() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(),
            List.of(3),
            List.of(4),
            List.of(3),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithMultipleCycles() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(0),
            List.of(3),
            List.of(4),
            List.of(2),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithIsolatedSelfCycle() {
        List<List<Integer>> graph = List.of(
            List.of(1),
            List.of(),
            List.of(),
            List.of(3),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testCompletelyDisjointGraphWithoutEdges() {
        List<List<Integer>> graph = List.of(
            List.of(),
            List.of(),
            List.of(),
            List.of(),
            List.of()
        );

        assertFalse(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDisjointGraphWithMultipleSelfLoopingVertices() {
        List<List<Integer>> graph = List.of(
            List.of(0),
            List.of(),
            List.of(2),
            List.of(4),
            List.of()
        );

        assertTrue(DfsCycleDetection.solve(graph));
    }

    @Test
    void testDirectedAcyclicGraphWithSharedDestination() {
        List<List<Integer>> graph = List.of(
            List.of(1, 2),
            List.of(2),
            List.of()
        );

        assertFalse(DfsCycleDetection.solve(graph));
    }
}