package io.practice.djikstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// algo:
// all vertices in set q -> init all vertices pred to null and shortest[v] except s to inf -> loop while set q not empty
// -> 1. set the shortest[u] based on pred[u]+weight(v,u) 2. relax all edges from u(involving setting all neighboring vertices
// new shortest distance if any and subsequently setting their pred) 3. remove u from q

// inputs:
// graph: adjacency list depecting a graph of connected nodes
// weight: adjacency list depecting weight[i][j] for a node i and edge j

// returns shortest path to vertex z
class FindShortestPath {
    static int solve(List<List<Integer>> graph, List<List<Integer>> weights, int s, int z) {
        if(z < 0 || z >= graph.size()) return -1;

        int[] sp = new int[graph.size()], pred = new int[graph.size()];
        Arrays.fill(sp, 0, sp.length, Integer.MAX_VALUE);
        sp[s]=0;
        // init the spMap and vertices in pq
        List<Integer> heap = new ArrayList<>();
        List<Integer> indexes = new ArrayList<>();
        for (int v = 0; v < graph.size(); v++) {
            SpPriorityQueue.insertV(heap, v, indexes);
        }
        
        SpPriorityQueue.swap(heap, s, 0, indexes);

        while(!heap.isEmpty()) {
            int u = SpPriorityQueue.extractMin(heap, sp, indexes); // min(sp[u])
            // relax edges from u
            for (int vidx = 0; vidx < weights.get(u).size(); vidx++) {
                int d = sp[u] + weights.get(u).get(vidx);
                int v = graph.get(u).get(vidx); // the actual vertex v adjacent to u
                // update sp[v] iff the current sp to v is greater than d
                if(d < sp[v]) {
                    // pred[v] = u;
                    sp[v] = d;
                    SpPriorityQueue.heapify(heap, sp, indexes.get(v), indexes); // todo: fix this after sp[v] gets changed
                }
            }
            if(sp[u] == Integer.MAX_VALUE) return -1;
        }
        return sp[z];
    }

    

    static class SpPriorityQueue {
        // insert vertex v to the pq and store its sp value 'd' from source in the map
        static void insertV(List<Integer> q, int v, List<Integer> indexes) {
            q.add(v);
            indexes.add(v);            
        }
        
        private static void siftUp(List<Integer> q, int i, int[] spMap, List<Integer> indexes) {
            if(i <= 0) return;
            int p = (i-1)/2;
            if(spMap[q.get(p)] > spMap[q.get(i)]) {
                swap(q, p, i, indexes);
                siftUp(q, p, spMap, indexes);
            }
        }
        private static void swap(List<Integer> q, int p, int i, List<Integer> indexes) {
            int tmpP = q.get(p), tmpI = q.get(i);
            indexes.set(tmpP, i); 
            indexes.set(tmpI, p); 

            q.set(p, tmpI); // child vertex at i now at index p
            q.set(i, tmpP); // vertex p now at index i
        }
        
        // extract the least sp[u]
        static int extractMin(List<Integer> q, int[] spMap, List<Integer> indexes) {
            int u = q.get(0);
            swap(q, 0, q.size()-1, indexes);
            q.removeLast();
            // indexes.removeLast();
            siftDown(q, 0, spMap, indexes);
            return u;
        }

        private static void siftDown(List<Integer> q, int i, int[] spMap, List<Integer> indexes) {
            if(i>=q.size()/2) return;
            int min = i, l = 2*i+1, r = 2*i+2;
            if(l < q.size() && spMap[q.get(l)] < spMap[q.get(min)]) {
                min = l;
            }
            if(r < q.size() && spMap[q.get(r)] < spMap[q.get(min)]) {
                min = r;
            }

            if(min != i) {
                swap(q, i, min, indexes);
                siftDown(q, min, spMap, indexes);
            }
        }
        
        static void heapify(List<Integer> q, int[] spMap, int heapIdx, List<Integer> indexes) {
            siftUp(q, heapIdx, spMap, indexes);
        }
    }
}
