package Graph;
import java.util.*;

public class Solution {
    public void dfs(int[][] graph, int src, List<List<Integer>> paths, List<Integer> path) {
        path.add(src);

        if (src == graph.length - 1) {
            paths.add(new ArrayList<>(path));
        } else {
            for (int u : graph[src]) {
                dfs(graph, u, paths, path);
            }
        }
        
        // for remove last vertices
        path.remove(path.size() - 1);
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(graph, 0, paths, path);

        return paths;
    }
}