package Graph;

import java.util.*;

public class dfs {
    public static void main(String[] args) {
        int[][] adj = {
                {0, 1, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {0, 1, 0, 1, 0},
                {0, 1, 1, 0, 1},
                {1, 1, 0, 1, 0}
        };
        int V = 5;
        boolean[] vis = new boolean[V];
        ArrayList<Integer> result = new ArrayList<>();

        System.out.println("DFS Traversal: " + dfsWithStack(V, adj));

        dfsRecursive(0, adj, vis, result);

        System.out.println("DFS Traversal: " + result);
    }

    static ArrayList<Integer> dfsWithStack(int V, int[][] adj) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();

        st.push(0);

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                vis[node] = true;
                result.add(node);
            }

            for (int i = V - 1; i >= 0; i--) {
                if (adj[node][i] == 1 && !vis[i]) {
                    st.push(i);
                }
            }
        }
        return result;
    }


    static void dfsRecursive(int node, int[][] adj, boolean[] vis, ArrayList<Integer> result) {
        // Mark current node as visited and add to result
        vis[node] = true;
        result.add(node);

        // Look for neighbors in the adjacency matrix row
        for (int i = 0; i < adj.length; i++) {
            // If there is an edge and the neighbor hasn't been visited
            if (adj[node][i] == 1 && !vis[i]) {
                dfsRecursive(i, adj, vis, result);
            }
        }
    }
}
