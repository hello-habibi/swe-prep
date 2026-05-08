import java.util.*;

public class Solution {
    public void dfs(ArrayList<ArrayList<Integer>> adj, int[] visited, int src) {
        visited[src] = 1;

        for (int u : adj.get(src)) {
            if (visited[u] == 0) {
                dfs(adj, visited, u);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int n = isConnected.length;
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }

            }
        }

        int counter = 0;
        int[] visited = new int[n];

        for (int i = 0; i < n; i++) {
            if (visited[i] != 1) {
                counter++;

                dfs(adj, visited, i);
            }
        }

        return counter;
    }
}
