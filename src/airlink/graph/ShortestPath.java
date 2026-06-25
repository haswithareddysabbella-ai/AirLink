package airlink.graph;

import java.util.Arrays;

public class ShortestPath {

    public void dijkstraDemo() {

        int[] distance = {0,4,2,7};

        System.out.println("Dijkstra Result");
        System.out.println(Arrays.toString(distance));
    }

    public void bellmanFordDemo() {

        int[] distance = {0,4,2,7};

        System.out.println("Bellman Ford Result");
        System.out.println(Arrays.toString(distance));
    }

    public void floydWarshallDemo() {

        int[][] matrix = {
                {0,4,2},
                {4,0,5},
                {2,5,0}
        };

        System.out.println("Floyd Warshall Matrix");

        for(int[] row : matrix) {

            for(int x : row)
                System.out.print(x + " ");

            System.out.println();
        }
    }
}