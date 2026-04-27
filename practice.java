package Graph;

import java.util.*;

public class practice {

    static void main(String[] args) {
    int[][] adj={
            {0,1,0,0,1},
            {1,0,1,1,1},
            {0,1,0,1,0},
            {0,1,1,0,1},
            {1,1,0,1,0},

    };
//    ArrayList<Integer> ans=bfs(5,adj);
//        System.out.println(ans);
//        bfsWaterJug(4,3,2);
//
//        dfsWaterJug(0,0,4,3,2);

        int[][] start={
                {1,2,3},
                {4,5,6},
                {0,7,8},
        };
        bfs8(start,2,0);

    }

    static ArrayList<Integer> bfs(int V,int[][] adj){
        ArrayList<Integer> result=new ArrayList<>();
        boolean vis[]=new boolean[V];
        Queue<Integer> q= new LinkedList<>();

        q.add(0);
        vis[0]=true;

        while(!q.isEmpty()){
            Integer node=q.poll();
            result.add(node);

            for(int i=0;i<V;i++){
                if(adj[node][i]==1 && !vis[i]){
                    vis[i]=true;
                    q.add(i);
                }
            }
        }
        return result;
    }

    public static class State{
        int x;
        int y;
        State(int x,int y){
            this.x=x;
            this.y=y;
        }
    }

    public static void bfswater(int m,int n,int d){
        Queue<State> q=new LinkedList<>();
        Set<String> visited=new HashSet<>();

        q.add(new State(0,0));

        while(!q.isEmpty()){
            State curr=q.poll();
            int x=curr.x;
            int y=curr.y;

            String key=x+""+y;
            if(visited.contains(key)) continue;
            visited.add(key);

            if(x==d || y==d){
                System.out.println("THe bfs solution is "+x+""+y);
                return;
            }

            q.add(new State(m,y));
            q.add(new State(x,n));
            q.add(new State(0,y));
            q.add(new State(x,0));
            q.add(new State(x-Math.min(x,n-y),y+Math.min(x,n-y)));
            q.add(new State(x+Math.min(y,m-x),y-Math.min(y,m-x)));

        }
        System.out.println("No solution");
    }
    static Set<State> visiteddfs=new HashSet<>();

    public static boolean dfsWater(int x,int y,int m,int n,int d){
        String key=x+""+y;
        if(visiteddfs.contains(key)) return false;

        if(x==d||y==d){
            System.out.println("DFS Solution is "+x+""+y);
            return true;
        }

        return dfsWater(m,y,x,y,d)|| dfsWater(x,n,m,n,d) || dfsWater(0,y,m,n,d) || dfsWater(x,0,m,n,d) || dfsWater(x-Math.min(x,n-y),y+Math.min(x,n-y),m,n,d)
                || dfsWater(x+Math.min(y,m-x),y-Math.min(y,m-x),m,n,d);
    }

    public static class State8{
        int[][] board;
        int x;
        int y;

        State8(int[][] b,int x,int y){
            this.board=new int[3][3];
            for(int i=0;i<3;i++){
                this.board[i]=b[i].clone();
            }
            this.x=x;
            this.y=y;
        }
    }


    static int[][] goal={
            {1,2,3},
            {4,5,6},
            {7,8,0},
    };

    public static boolean isGoal(int[][] board){
        return Arrays.deepEquals(board,goal);
    }
    static int[] dx={-1,1,0,0};
    static int[] dy={0,0,-1,1};

    public static void bfs8(int[][] board,int sx,int sy){
        Queue<State8> q=new LinkedList<>();
        Set<String> visited=new HashSet<>();

        q.add(new State8(board,sx,sy));
        visited.add(Arrays.deepToString(board));
        int steps=0;
        while(!q.isEmpty()){
            State8 curr=q.poll();
            steps++;

            if(isGoal(curr.board)){
                System.out.println("Solution obtained steps"+steps);
                return;
            }

            for(int i=0;i<4;i++){
                int nx=curr.x+dx[i];
                int ny=curr.y+dy[i];

                if(nx>=0 && nx<3 && ny>=0 && ny<3){
                    int[][] newb=new int[3][3];
                    for(int j=0;j<3;j++) newb[j]=curr.board[j].clone();

                    newb[curr.x][curr.y]=newb[nx][ny];
                    newb[nx][ny]=0;

                    String key=Arrays.deepToString(newb);
                    if(!visited.contains(key)){
                        visited.add(key);
                        q.add(new State8(newb,nx,ny));
                    }
                }
            }

        }

        System.out.println(("No solution"));

    }
}


