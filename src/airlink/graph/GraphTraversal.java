package airlink.graph;

import java.util.*;

public class GraphTraversal {

    private Map<Integer, List<Integer>> graph = new HashMap<>();

    public void addEdge(int u, int v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.get(u).add(v);
    }

    public void bfs(int start) {

        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {

            int node = q.poll();
            System.out.print(node + " ");

            for (int nbr : graph.getOrDefault(node, new ArrayList<>())) {

                if (!visited.contains(nbr)) {
                    visited.add(nbr);
                    q.add(nbr);
                }
            }
        }
    }

    public void dfs(int node, Set<Integer> visited) {

        visited.add(node);
        System.out.print(node + " ");

        for (int nbr : graph.getOrDefault(node, new ArrayList<>())) {

            if (!visited.contains(nbr))
                dfs(nbr, visited);
        }
    }
}