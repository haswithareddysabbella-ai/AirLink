package airlink.graph;

import java.util.Arrays;

public class MSTModule {

    public void kruskalDemo() {

        int[][] edges = {
                {1,2,4},
                {1,3,2},
                {2,3,5}
        };

        Arrays.sort(edges, (a,b)->a[2]-b[2]);

        System.out.println("Minimum Spanning Tree Edges:");

        for(int[] e : edges) {
            System.out.println(
                    e[0] + " - " +
                    e[1] + " : " +
                    e[2]);
        }
    }
}