package io.practice.djikstra;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindShortestPathTest {

    // Helper method to build adjacency lists easily
    private List<List<Integer>> buildAdjacencyList(Integer[][] data) {
        List<List<Integer>> list = new ArrayList<>();
        for (Integer[] row : data) {
            list.add(Arrays.asList(row));
        }
        return list;
    }

    @Test
    public void testShortestPathWithMultipleRoutes() {
        // Graph:
        // 0 -> 1 (w:5), 0 -> 2 (w:1)
        // 1 -> 3 (w:2)
        // 2 -> 1 (w:1), 2 -> 3 (w:6)

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {3},
            {1, 3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {5, 1},
            {2},
            {1, 6},
            {}
        });

        // 0 -> 2 -> 1 = 1 + 1 = 2
        assertEquals(
            2,
            FindShortestPath.solve(graph, weights, 0, 1)
        );

        // 0 -> 2 -> 1 -> 3 = 1 + 1 + 2 = 4
        assertEquals(
            4,
            FindShortestPath.solve(graph, weights, 0, 3)
        );
    }

    @Test
    public void testArbitrarySourceWithMultipleRoutes() {
        // Same graph, but start from node 2:
        //
        // 2 -> 1 (w:1)
        // 2 -> 3 (w:6)
        // 1 -> 3 (w:2)
        //
        // Shortest path:
        // 2 -> 1 -> 3 = 1 + 2 = 3

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {3},
            {1, 3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {5, 1},
            {2},
            {1, 6},
            {}
        });

        assertEquals(
            1,
            FindShortestPath.solve(graph, weights, 2, 1)
        );

        assertEquals(
            3,
            FindShortestPath.solve(graph, weights, 2, 3)
        );
    }

    @Test
    public void testTargetIsSource() {
        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {5},
            {}
        });

        // Source = 0, Target = 0
        assertEquals(
            0,
            FindShortestPath.solve(graph, weights, 0, 0)
        );

        // Source = 1, Target = 1
        // This specifically tests a non-zero source.
        assertEquals(
            0,
            FindShortestPath.solve(graph, weights, 1, 1)
        );
    }

    @Test
    public void testDirectPathIsShortest() {
        // Graph:
        // 0 -> 1 (w:2)
        // 0 -> 2 (w:8)
        // 1 -> 2 (w:7)

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {2},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {2, 8},
            {7},
            {}
        });

        // Source = 0, Target = 2
        // Direct:   0 -> 2       = 8
        // Indirect: 0 -> 1 -> 2  = 2 + 7 = 9

        assertEquals(
            8,
            FindShortestPath.solve(graph, weights, 0, 2)
        );
    }

    @Test
    public void testArbitrarySourceDirectPath() {
        // Graph:
        // 0 -> 1 (w:2)
        // 0 -> 2 (w:8)
        // 1 -> 2 (w:7)
        //
        // Start from 1:
        // 1 -> 2 = 7

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {2},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {2, 8},
            {7},
            {}
        });

        assertEquals(
            7,
            FindShortestPath.solve(graph, weights, 1, 2)
        );
    }

    @Test
    public void testTargetUnreachable() {
        // Graph:
        // 0 -> 1 (w:3)
        // 2 -> 3 (w:1)
        //
        // Source = 0, Target = 2
        // Target is unreachable.

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {},
            {3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {3},
            {},
            {1},
            {}
        });

        assertEquals(
            -1,
            FindShortestPath.solve(graph, weights, 0, 2)
        );
    }

    @Test
    public void testUnreachableFromArbitrarySource() {
        // Same graph:
        // 0 -> 1
        // 2 -> 3
        //
        // Source = 2, Target = 0
        // There is no path from 2 to 0.

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {},
            {3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {3},
            {},
            {1},
            {}
        });

        assertEquals(
            -1,
            FindShortestPath.solve(graph, weights, 2, 0)
        );
    }

    @Test
    public void testLinearGraph() {
        // Graph:
        // 0 -> 1 -> 2 -> 3

        List<List<List<Integer>>> unused = null;

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {2},
            {3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {10},
            {20},
            {30},
            {}
        });

        // Source = 0, Target = 3
        // 0 -> 1 -> 2 -> 3 = 60

        assertEquals(
            60,
            FindShortestPath.solve(graph, weights, 0, 3)
        );
    }

    @Test
    public void testLinearGraphWithArbitrarySource() {
        // Graph:
        // 0 -> 1 -> 2 -> 3
        //
        // Source = 2, Target = 3
        // 2 -> 3 = 30

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {2},
            {3},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {10},
            {20},
            {30},
            {}
        });

        assertEquals(
            30,
            FindShortestPath.solve(graph, weights, 2, 3)
        );
    }

    @Test
    public void testArbitrarySourceLongerPath() {
        // Graph:
        // 0 -> 1 (10)
        // 0 -> 2 (1)
        // 2 -> 3 (2)
        // 3 -> 4 (3)
        // 1 -> 4 (2)
        //
        // Starting from 2:
        //
        // 2 -> 3 -> 4 = 1 + 2 + 3 = 6

        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {4},
            {3},
            {4},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {10, 1},
            {2},
            {2},
            {3},
            {}
        });

        assertEquals(
            5,
            FindShortestPath.solve(graph, weights, 2, 4)
        );
    }

    @Test
    public void testGraphWithCycles() {
        // Graph:
        // 0 -> 1 (w: 2)
        // 1 -> 0 (w: 2)  (cycle here)
        // 1 -> 2 (w: 3)
        // 0 -> 2 (w: 10)
        
        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1, 2},
            {0, 2},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {2, 10},
            {2, 3},
            {}
        });

        assertEquals(
            5,
            FindShortestPath.solve(graph, weights, 0, 2)
        );
    }

    @Test
    public void testSelfLoop() {
        // Graph:
        // 0 -> 0 (w: 5)
        // 0 -> 1 (w: 2)
        
        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {0, 1},
            {}
        });

        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {5, 2},
            {}
        });

        assertEquals(
            2,
            FindShortestPath.solve(graph, weights, 0, 1)
        );
    }

    @Test
    public void testOutOfBoundsSourceAndTarget() {
        List<List<Integer>> graph = buildAdjacencyList(new Integer[][]{
            {1},
            {}
        });
        List<List<Integer>> weights = buildAdjacencyList(new Integer[][]{
            {5},
            {}
        });
        assertEquals(-1, FindShortestPath.solve(graph, weights, 0, 5));
        assertEquals(-1, FindShortestPath.solve(graph, weights, 5, 1)); 
    }
}