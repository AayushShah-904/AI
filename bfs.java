package Graph;

import java.util.*;

public class bfs {
    public static void main(String[] args) {
        int[][] adjMatrix = {
                {0, 1, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {0, 1, 0, 1, 0},
                {0, 1, 1, 0, 1},
                {1, 1, 0, 1, 0}
        };
        ArrayList<Integer> result = bfsOfGraph(5, adjMatrix);
        System.out.println(result);
    }

    static ArrayList<Integer> bfsOfGraph(int V, int[][] adj) {
        ArrayList<Integer> bfs = new ArrayList<>();
        boolean vis[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        vis[0] = true;

        while (!q.isEmpty()) {
            Integer node = q.poll();
            bfs.add(node);

            for (int neighbor = 0; neighbor < V; neighbor++) {
                if (adj[node][neighbor] == 1 && !vis[neighbor]) {
                    vis[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
        return bfs;
    }
}
