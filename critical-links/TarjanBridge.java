import java.util.*;

public class TarjanBridge {

    private int time = 0;
    private List<List<Integer>> graph;
    private List<List<Integer>> bridges;

    public List<List<Integer>> criticalConnections(int n,
                                                   List<List<Integer>> edges) {

        graph = new ArrayList<>();
        bridges = new ArrayList<>();

        for(int i=0;i<n;i++)
            graph.add(new ArrayList<>());

        for(List<Integer> e : edges){
            graph.get(e.get(0)).add(e.get(1));
            graph.get(e.get(1)).add(e.get(0));
        }

        int[] disc = new int[n];
        int[] low = new int[n];

        Arrays.fill(disc, -1);

        dfs(0, -1, disc, low);
        return bridges;
    }

    private void dfs(int u, int parent,
                     int[] disc, int[] low){

        disc[u] = low[u] = time++;

        for(int v : graph.get(u)){

            if(v == parent) continue;

            if(disc[v] == -1){
                dfs(v, u, disc, low);

                low[u] = Math.min(low[u], low[v]);

                if(low[v] > disc[u])
                    bridges.add(Arrays.asList(u,v));
            }
            else
                low[u] = Math.min(low[u], disc[v]);
        }
    }
}