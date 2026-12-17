# Rat in Maze

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a square binary matrix **maze[][]**  containing values **0** and **1**, find all possible paths for a rat to travel from the top-left cell to the bottom-right cell. The rat can move in four directions: up(U), down(D), left(L), and right(R).

- 1 represents an open cell through which the rat can move.
- 0 represents a blocked cell that cannot be traversed.

The rat can move only through open cells and cannot visit the same cell more than once in a path. Return all valid paths as strings consisting of 'U', 'D', 'L', and 'R', representing the sequence of moves taken by the rat.

 **Note:** Return the paths in lexicographically increasing order. If no valid path exists, return an empty list.

 **Examples:** 

```
Input: maze[][] = [[1, 0, 0, 0], [1, 1, 0, 1], [1, 1, 0, 0], [0, 1, 1, 1]]
Output: ["DDRDRR", "DRDDRR"]
Explanation: There are two valid paths from the source cell (0, 0) to the destination cell (3, 3).

``` ```
Input: maze[][] = [[1, 0], [1, 0]]
Output: []
Explanation: No path exists as the destination cell (1, 1) is blocked.

```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T07:41:56.566Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<String> ratInMaze(int[][] m) {
        ArrayList<String> ans = new ArrayList<>();
        int n = m.length;
        boolean[][] vis = new boolean[n][n];

        solve(0, 0, m, vis, n, "", ans);
        return ans;
    }

    void solve(int r, int c, int[][] m, boolean[][] vis, int n, String path, ArrayList<String> ans) {
        
        if (r < 0 || c < 0 || r >= n || c >= n || m[r][c] == 0 || vis[r][c]) {
            return;
        }
        if (r == n - 1 && c == n - 1) {
            ans.add(path);
            return;
        }
        vis[r][c] = true;
        solve(r + 1, c, m, vis, n, path + "D", ans);
        solve(r, c - 1, m, vis, n, path + "L", ans);
        solve(r, c + 1, m, vis, n, path + "R", ans);
        solve(r - 1, c, m, vis, n, path + "U", ans);
        
        vis[r][c] = false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rat-in-a-maze-problem/1)