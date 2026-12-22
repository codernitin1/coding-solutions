# N-Queens

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The **n-queens** puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return *all distinct solutions to the **n-queens puzzle***. You may return the answer in **any order**.

Each solution contains a distinct board configuration of the n-queens' placement, where `'Q'` and `'.'` both indicate a queen and an empty space, respectively.

 

Original
Java
 **Example 1:** 

```
Input: n = 4
Output: [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
Explanation: There exist two distinct solutions to the 4-queens puzzle as shown above

```

 **Example 2:** 

```
Input: n = 1
Output: [["Q"]]

```

 

 **Constraints:** 

- `1 <= n <= 9`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 80.91%)  
**Memory:** 46 MB (beats 77.02%)  
**Submitted:** 2026-12-22T08:37:11.753Z  

```java
class Solution {
    public List<List<String>> solveNQueens(int n) {
        char[][] arr = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(arr[i], '.');
        }
        List<List<String>> ans = new ArrayList<>();
        solve(0, arr, ans, n);
        return ans;
    }

    public void solve(int row, char[][] arr, List<List<String>> ans, int n) {
        if (row == n) {
            List<String> ds = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                ds.add(new String(arr[i]));
            }
            ans.add(ds);
            return;
        }
        for (int i = 0; i < n; i++) {
            if (isValid(row, i, arr)) {
                arr[row][i] = 'Q';
                solve(row + 1, arr, ans, n);
                arr[row][i] = '.';
            }
        }
    }

    public boolean isValid(int row, int col, char[][] arr) {

        for (int i = 0; i < row; i++) {
            if (arr[i][col] == 'Q') return false;
        }
      
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (arr[i][j] == 'Q') return false;
        }
      
        for (int i = row, j = col; i >= 0 && j < arr.length; i--, j++) {
            if (arr[i][j] == 'Q') return false;
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/n-queens/)