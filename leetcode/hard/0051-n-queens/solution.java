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