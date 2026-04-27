package Graph;
import java.util.*;

public class WaterJug {
    public static class State {
        int x, y;
        public State(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void solveBFS(int m, int n, int d) {
        Queue<State> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(new State(0, 0));

        while (!queue.isEmpty()) {
            State curr = queue.poll();
            int x = curr.x;
            int y = curr.y;

            String key = x + "," + y;
            if (visited.contains(key)) continue;
            visited.add(key);

            if (x == d || y == d) {
                System.out.println("BFS: Solution found at (" + x + "," + y + ")");
                return;
            }

            // 1. Fill Jug 1
            queue.add(new State(m, y));
            // 2. Fill Jug 2
            queue.add(new State(x, n));
            // 3. Empty Jug 1
            queue.add(new State(0, y));
            // 4. Empty Jug 2
            queue.add(new State(x, 0));
            // 5. Pour Jug 1 -> Jug 2
            int p1 = Math.min(x, n - y);
            queue.add(new State(x - p1, y + p1));
            // 6. Pour Jug 2 -> Jug 1
            int p2 = Math.min(y, m - x);
            queue.add(new State(x + p2, y - p2));
        }
        System.out.println("BFS: No solution");
    }

    // Static set for DFS to track visited states across recursive calls
    static Set<String> visitedDFS = new HashSet<>();

    public static boolean solveDFS(int x, int y, int m, int n, int d) {
        String key = x + "," + y;
        if (visitedDFS.contains(key)) return false;

        visitedDFS.add(key);

        if (x == d || y == d) {
            System.out.println("DFS: Solution found at (" + x + "," + y + ")");
            return true;
        }

        // Try all 6 possible moves
        return solveDFS(m, y, m, n, d) || // Fill M
                solveDFS(x, n, m, n, d) || // Fill N
                solveDFS(0, y, m, n, d) || // Empty M
                solveDFS(x, 0, m, n, d) || // Empty N
                solveDFS(x - Math.min(x, n - y), y + Math.min(x, n - y), m, n, d) || // Pour M->N
                solveDFS(x + Math.min(y, m - x), y - Math.min(y, m - x), m, n, d);   // Pour N->M
    }

    public static void main(String[] args) {
        int jug1 = 4, jug2 = 3, target = 2;

        System.out.println("Testing BFS:");
        solveBFS(jug1, jug2, target);

        System.out.println("\nTesting DFS:");
        visitedDFS.clear(); // Clear static set before running
        if (!solveDFS(0, 0, jug1, jug2, target)) {
            System.out.println("DFS: No solution");
        }
    }
}