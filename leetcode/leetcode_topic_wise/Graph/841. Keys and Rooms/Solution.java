import java.util.*;

class Solution {
    public void dfs(List<List<Integer>> rooms, boolean[] visited, int src) {
        visited[src] = true;

        for (int u : rooms.get(src)) {
            if (visited[u] == false) {
                dfs(rooms, visited, u);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();

        boolean[] visited = new boolean[n];
        dfs(rooms, visited, 0);

        for (int i = 0; i < n; i++) {
            if (visited[i] == false) return false;
        }

        return true;
    }
}