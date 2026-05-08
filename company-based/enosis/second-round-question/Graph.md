# Graph Problems

- [Graph Problems](#graph-problems)
    - [994. Rotting Oranges](#994-rotting-oranges)
    - [200. Number of Islands](#200-number-of-islands)
    - [2316. Count Unreachable Pairs of Nodes in an Undirected Graph](#2316-count-unreachable-pairs-of-nodes-in-an-undirected-graph)
    - [207. Course Schedule](#207-course-schedule)
    - [210. Course Schedule II - Topological Sorting](#210-course-schedule-ii---topological-sorting)
    - [130. Surrounded Regions](#130-surrounded-regions)


### 994. Rotting Oranges

You are given an m x n grid where each cell can have one of three values:

    0 representing an empty cell,
    1 representing a fresh orange, or
    2 representing a rotten orange.

Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.

Return the minimum number of minutes that must elapse until no cell has a fresh orange. 
If this is impossible, return -1.



```c++
class Solution {
public:
    int orangesRotting(vector<vector<int>>& grid) {
        int m = grid.size();    //  row
        int n = grid[0].size(); //  col
        
        vector<vector<int>> vis(m, vector<int>(n, 0));
        // {{row, col}, level}
        queue<pair<pair<int, int>, int>> q;
        int freshCount = 0;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.push({{i, j}, 0});
                    vis[i][j] = 1;
                }
                
                if (grid[i][j] == 1) freshCount++;
            }
        }
        
        int times = 0;
        int count = 0;
        int dx[] = {-1, 0, +1, 0};
        int dy[] = {0, +1, 0, -1};
        
        while (!q.empty()) {
            int r = q.front().first.first;
            int c = q.front().first.second;
            int tm = q.front().second;
            
            times = max(times, tm);
            
            q.pop();
            // all for movements;
            for (int i = 0; i < 4; i++) {
                int nr = r + dx[i];
                int nc = c + dy[i];
                
                // isValid cooradinates + not visited + grid[i][j] is 1
                if (nr >= 0 and nr < m and nc >= 0 and nc < n and 
                   vis[nr][nc] != 1 and grid[nr][nc] == 1) {
                    count++;
                    q.push({{nr, nc}, tm + 1});
                    vis[nr][nc] = 1;
                }
            }
        }
        
        if (count != freshCount) return -1;
        
        return times;
    }
};
```

### 200. Number of Islands

Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water), return the number of islands.

An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

 
```
Example 1:

Input: grid = [
  ["1","1","1","1","0"],
  ["1","1","0","1","0"],
  ["1","1","0","0","0"],
  ["0","0","0","0","0"]
]
Output: 1
```

```cpp
class Solution {
public:
    bool dfs(int x, int y, vector<vector<char>> &grid) {
        if (x < 0 or y < 0 or x >= grid.size() or y >= grid[0].size() or grid[x][y] == '0') {
            return false;
        }
        
        grid[x][y] = '0';
        return dfs(x + 1, y, grid) + dfs(x - 1, y, grid) + dfs(x, y + 1, grid) + dfs(x, y-1, grid);
    }
    
    int numIslands(vector<vector<char>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    dfs(i, j, grid);
                    count++;
                }
            }
        }
        
        return count;
    }
};
```

### 2316. Count Unreachable Pairs of Nodes in an Undirected Graph

You are given an integer n. There is an undirected graph with n nodes, numbered from 0 to n - 1. You are given a 2D integer array edges where edges[i] = [ai, bi] denotes that there exists an undirected edge connecting nodes ai and bi.

Return the number of pairs of different nodes that are unreachable from each other.

```
Input: n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
Output: 14
Explanation: There are 14 pairs of nodes that are unreachable from each other:
[[0,1],[0,3],[0,6],[1,2],[1,3],[1,4],[1,5],[2,3],[2,6],[3,4],[3,5],[3,6],[4,6],[5,6]].
Therefore, we return 14.
```

```cpp
class Solution {
public:
    void dfs(int src, vector<vector<int>>& adj, vector<bool>& vis, long long &count) {
        vis[src] = true;
        
        count++;
        for (auto u : adj[src]) {
            if (!vis[u]) {
                dfs(u, adj, vis, count);
            }
        }
    }
    
    long long countPairs(int n, vector<vector<int>>& edges) {
        vector<vector<int>> adj(n);
        
        for (auto edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }
        
        vector<bool> vis(n, false);
        long long result = 0;
        int visCount = n;
        
        for (int i = 0; i < n; i++) {
            long long count = 0;
            if (!vis[i]) {
                dfs(i, adj, vis, count);
                result += count * (visCount - count);
                visCount -= count;
            }
        }
        
        return result;
    }
};
```

### 207. Course Schedule

There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai.

For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.
Return true if you can finish all courses. Otherwise, return false.
 
```
Example 1:

Input: numCourses = 2, prerequisites = [[1,0]]
Output: true
Explanation: There are a total of 2 courses to take. 
To take course 1 you should have finished course 0. So it is possible.
```

```c++
class Solution {
public:
    bool canFinish(int numCourses, vector<vector<int>>& p) {
        // create adjList
        vector<vector<int>> adj(numCourses);
        vector<int> indegree(numCourses, 0);
        
        for (int i = 0; i < p.size(); i++) {
            adj[p[i][1]].push_back(p[i][0]); // Directed
            indegree[p[i][0]]++;
        }
        
        queue<int> q;
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.push(i);
            }
        }
        
        int count = 0;
        while (!q.empty()) {
            int node = q.front();
            q.pop();
            
            count++;
            for (auto it : adj[node]) {
                if (--indegree[it] == 0) {
                    q.push(it);
                }
            }
        }
        
        return count == numCourses;
    }
};
```

### 210. Course Schedule II - Topological Sorting

There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai.

For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1.
Return the ordering of courses you should take to finish all courses. If there are many valid answers, return any of them. If it is impossible to finish all courses, return an empty array.

 
```
Example 1:

Input: numCourses = 2, prerequisites = [[1,0]]
Output: [0,1]
Explanation: There are a total of 2 courses to take. To take course 1 you should have finished course 0. So the correct course order is [0,1].
```

```c++
class Solution {
public:
    vector<int> findOrder(int numCourses, vector<vector<int>>& p) {
        // create adjList
        vector<vector<int>> adj(numCourses);
        vector<int> indegree(numCourses, 0);
        
        for (auto &v : p) {
            adj[v[1]].push_back(v[0]);
            indegree[v[0]]++;
        }
        
        queue<int> q;
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.push(i);
            }
        }
        
        vector<int> topo;
        while (!q.empty()) {
            int node = q.front();
            q.pop();
            
            topo.push_back(node);
            
            for (auto it : adj[node]) {
                if (--indegree[it] == 0) {
                    q.push(it);
                }
            }
        }
        
        if (topo.size() == numCourses) {
            return topo;
        } 
        
        return {};
    }
};
```

### 130. Surrounded Regions

Given an m x n matrix board containing 'X' and 'O', capture all regions that are 4-directionally surrounded by 'X'.

A region is captured by flipping all 'O's into 'X's in that surrounded region.

![images](https://assets.leetcode.com/uploads/2021/02/19/xogrid.jpg)

```
Input: board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]
Output: [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]
Explanation: Notice that an 'O' should not be flipped if:
- It is on the border, or
- It is adjacent to an 'O' that should not be flipped.
The bottom 'O' is on the border, so it is not flipped.
The other three 'O' form a surrounded region, so they are flipped.
```

```c++
class Solution {
public:
    /*
    To solve this problem we need check [1st row and last row] [1st col and last col]
    and if you find any 'O' in this rows and cols, find out the it's adjacent 'O''s
    and checkmark it. we cannot flip this O. else every O we can flip;
    */
    int dx[4] = {-1, 0, +1, 0};
    int dy[4] = {0, +1, 0, -1};
    
    void dfs(int x, int y, vector<vector<char>> &board) {
        if (x < 0 or y < 0 or x >= board.size() or y >= board[0].size() or board[x][y] != 'O')
            return;
        board[x][y] = '#';
        
        for (int i = 0; i <= 3; i++) {
            dfs(x + dx[i], y + dy[i], board);
        }
    }
    
    void solve(vector<vector<char>>& board) {
        int m = board.size();
        int n = board[0].size();
        
        // we cannot flip anything 
        if (m <= 2 or n <= 2) return;
        
        // now call dfs for first row and last row '0'
        for (int i = 0; i < n; i++) {
            if (board[0][i] == 'O') {
                dfs(0, i, board);
            }
            if (board[m-1][i] == 'O') {
                dfs(m-1, i, board);
            }
        }
        
        // for first col and last col
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                dfs(i, 0, board);
            }
            if (board[i][n-1] == 'O') {
                dfs(i, n-1, board);
            }
        }
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
        
    }
};
```