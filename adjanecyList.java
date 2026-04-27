package Graph;

import java.util.ArrayList;

public class adjanecyList {
    static void main(String[] args) {
        int[][] graph = {
                {0, 1, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {0, 1, 0, 1, 0},
                {0, 1, 1, 0, 1},
                {1, 1, 0, 1, 0}
        };
        int v=5;

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }

        add(adj,0,1);
        add(adj,0,4);
        add(adj,1,4);
        add(adj,1,3);
        add(adj,1,2);
        add(adj,2,3);
        add(adj,3,4);
        add(adj,3,2);

        System.out.println(adj);
    }

    static void add(ArrayList<ArrayList<Integer>> adj,int u,int v){
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}
