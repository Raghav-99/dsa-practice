package io.practice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class DfsCycleDetection {
    static boolean solve(List<List<Integer>> graph) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0; i<graph.size(); i++) {
            map.put(i, graph.get(i));
        }
        Set<Integer> visited = new HashSet<>();
        for(int i=0; i<graph.size(); i++) {
            if(visited.contains(i)) 
               continue; 
            if(dfs(map, new HashSet<>(), visited, i))
                return true;
        }
        return false;
    }

    private static boolean dfs(Map<Integer, List<Integer>> adjList, Set<Integer> seen, Set<Integer> visited, int v) {
        if(seen.contains(v)) return true;
        if(visited.contains(v)) return false;
        seen.add(v);
        if(adjList.containsKey(v)) {
            for(int child : adjList.get(v)) {
                if(dfs(adjList, seen, visited, child)) return true;
            }
        }
        seen.remove(v);
        visited.add(v);
        return false;
    }
}