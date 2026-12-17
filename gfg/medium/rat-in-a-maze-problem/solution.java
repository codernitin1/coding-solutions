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
