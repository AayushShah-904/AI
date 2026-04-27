package Graph;

import java.util.*;

public class A8puzzle {

    public static class State {
        int[][] board;
        int x, y;
        // A* additions
        int g;          // cost so far (depth)
        int h;          // heuristic (Manhattan distance to goal)
        int f;          // f = g + h
        State parent;   // to reconstruct the solution path

        public State(int[][] b, int x, int y, int g, State parent) {
            this.board = new int[3][3];
            for (int i = 0; i < 3; i++) {
                this.board[i] = b[i].clone();
            }
            this.x = x;
            this.y = y;
            this.g = g;
            this.h = manhattan(b);
            this.f = this.g + this.h;
            this.parent = parent;
        }

        // Manhattan distance heuristic
        static int manhattan(int[][] board) {
            int dist = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int val = board[i][j];
                    if (val != 0) {
                        int targetRow = (val - 1) / 3;
                        int targetCol = (val - 1) % 3;
                        dist += Math.abs(i - targetRow) + Math.abs(j - targetCol);
                    }
                }
            }
            return dist;
        }
    }

    // ── Goal state (same as your original) ───────────────────────────────────
    static int[][] goal = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 0}
    };

    // ── pm() — your original print method, untouched ─────────────────────────
    public static void pm(int[][] arr) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ── Direction arrays (same as your BFS) ──────────────────────────────────
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    // ── isGoal() — same as your BFS ──────────────────────────────────────────
    static boolean isGoal(int[][] board) {
        return Arrays.deepEquals(board, goal);
    }

    // ── A* search (replaces your bfs8 method) ────────────────────────────────
    public static void astar8(int[][] start, int sx, int sy) {

        // PriorityQueue ordered by f = g + h  (replaces plain Queue)
        PriorityQueue<State> pq = new PriorityQueue<>(
                Comparator.comparingInt(s -> s.f)
        );

        // visited maps board-key -> best g seen  (replaces Set<String>)
        Map<String, Integer> visited = new HashMap<>();

        State startState = new State(start, sx, sy, 0, null);
        pq.add(startState);
        visited.put(Arrays.deepToString(start), 0);

        int statesExplored = 0;

        while (!pq.isEmpty()) {
            State curr = pq.poll();   // always the lowest-f state
            statesExplored++;

            if (isGoal(curr.board)) {
                System.out.println("Solution found!");
                System.out.println("Moves (optimal): " + curr.g);
                System.out.println("Total states explored: " + statesExplored);
                System.out.println();
                printSolution(curr);
                return;
            }

            for (int j = 0; j < 4; j++) {
                int nx = curr.x + dx[j];
                int ny = curr.y + dy[j];

                if (nx >= 0 && nx < 3 && ny >= 0 && ny < 3) {
                    int[][] newb = new int[3][3];
                    for (int k = 0; k < 3; k++) newb[k] = curr.board[k].clone();

                    // Swap blank (0) with neighbour — same as your BFS
                    newb[curr.x][curr.y] = newb[nx][ny];
                    newb[nx][ny] = 0;

                    String key = Arrays.deepToString(newb);
                    int newG = curr.g + 1;

                    // Only add if we haven't visited this state with a better g
                    if (!visited.containsKey(key) || newG < visited.get(key)) {
                        visited.put(key, newG);
                        pq.add(new State(newb, nx, ny, newG, curr));
                    }
                }
            }
        }

        System.out.println("No Solution");
    }

    // ── Print each step of the solution path ─────────────────────────────────
    static void printSolution(State goal) {
        List<State> path = new ArrayList<>();
        State s = goal;
        while (s != null) {
            path.add(s);
            s = s.parent;
        }
        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.println("Step " + i + "  [g=" + path.get(i).g
                    + "  h=" + path.get(i).h
                    + "  f=" + path.get(i).f + "]");
            pm(path.get(i).board);
            System.out.println();
        }
    }

    // ── main — hardcoded start state (no user input) ─────────────────────────
    public static void main(String[] args) {
        int[][] start = {
                {1, 2, 3},
                {4, 5, 6},
                {0, 7, 8}   // blank at (2,0)
        };

        System.out.println("Start state:");
        pm(start);
        System.out.println("\nGoal state:");
        pm(goal);
        System.out.println();

        astar8(start, 2, 0);
    }
}