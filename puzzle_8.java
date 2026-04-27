package Graph;

import java.util.*;

public class puzzle_8 {
         public static class State {
            int[][] board;
            int x, y;

            public State(int[][] b, int x, int y) {
                this.board = new int[3][3];
                for (int i = 0; i < 3; i++) {
                    this.board[i] = b[i].clone();
                }
                this.x = x;
                this.y = y;
            }
        }
        static int[][] goal = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 0}
        };

        public static void pm(int[][] arr)
        {
            for(int i=0;i<3;i++)
            {
                for(int j=0;j<3;j++)
                {
                    System.out.print(arr[i][j]+ " ");
                }
                System.out.println();
            }
        }
        static int[] dx = {-1, 1, 0, 0};
        static int[] dy = {0, 0, -1, 1};

        static boolean isGoal(int[][] board) {
            return Arrays.deepEquals(board, goal);
        }

        public static void bfs8(int[][] start, int sx, int sy) {
            Queue<State> q = new LinkedList<>();
            Set<String> visited = new HashSet<>();

            q.add(new State(start, sx, sy));
            visited.add(Arrays.deepToString(start));

            int statesExplored = 0;

            while (!q.isEmpty()) {
                State curr = q.poll();
                statesExplored++;

                if (isGoal(curr.board)) {
                    System.out.println("Solution Obtained!");
                    System.out.println("Total states explored: " + statesExplored);
                    return;
                }

                for (int j = 0; j < 4; j++) {
                    int nx = curr.x + dx[j];
                    int ny = curr.y + dy[j];

                    if (nx >= 0 && nx < 3 && ny >= 0 && ny < 3) {
                        int[][] newb = new int[3][3];
                        for (int k = 0; k < 3; k++) newb[k] = curr.board[k].clone();
                        // Swap blank (0) with the neighbor
                        newb[curr.x][curr.y] = newb[nx][ny];
                        newb[nx][ny] = 0;

                        String key = Arrays.deepToString(newb);
                        if (!visited.contains(key)) {
                            q.add(new State(newb, nx, ny));
                            visited.add(key);
                        }
                    }
                }
            }
            System.out.println("No Solution");
        }

    public static void dfs8(int[][] start, int sx, int sy)
    {
        Stack<State> q= new Stack<>();
        Set<String> visited= new HashSet<>();

        q.push(new State(start,sx,sy));
        visited.add(Arrays.deepToString(start));

        while(!q.isEmpty())
        {
            State curr= q.pop();

            if(isGoal(curr.board))
            {
                System.out.println("Solution Obtained");
                pm(curr.board);
                return;
            }

            for(int j=0;j<4;j++)
            {
                int nx=curr.x+dx[j];
                int ny=curr.y+dy[j];

                if(nx>=0 && nx<3 && ny>=0 && ny<3)
                {
                    int[][] newb= new int[3][3];

                    for(int k=0;k<3;k++)
                    {
                        newb[k]=curr.board[k].clone();
                    }

                    newb[curr.x][curr.y]=newb[nx][ny];
                    newb[nx][ny]=0;

                    String key= Arrays.deepToString(newb);
                    if(!visited.contains(key))
                    {

                        System.out.println();
                        q.push(new State(newb,nx,ny));
                        visited.add(key);
                    }
                    pm(newb);
                }
            }
        }

        System.out.println("No Solution");
    }


    static void main(String[] args) {
        int[][] start = {
                {1, 2, 3},
                {4, 5, 6},
                {0, 7, 8} // One move away from goal if you swap 0 and 7... wait, check goal!
        };
        // The blank is at (2,0)
//        bfs8(start, 2, 0);
        dfs8(start,2,0);
    }
}