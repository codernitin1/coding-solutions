import java.util.ArrayList;

class Solution {
    public ArrayList<String> ratInMaze(int[][] m) {
        ArrayList<String> ans = new ArrayList<>();
        int n = m.length;
        
        if (m[0][0] == 1) {
            solve(0, 0, m, n, "", ans);
        }
        return ans;
    }

    void solve(int r, int c, int[][] m, int n, String path, ArrayList<String> ans) {
        
        if (r < 0 || c < 0 || r >= n || c >= n || m[r][c] == 0) {
            return;
        }

        if (r == n - 1 && c == n - 1) {
            ans.add(path);
            return;
        }

        m[r][c] = 0;
        
        solve(r + 1, c, m, n, path + "D", ans);
        solve(r, c - 1, m, n, path + "L", ans);
        solve(r, c + 1, m, n, path + "R", ans);
        solve(r - 1, c, m, n, path + "U", ans);
        
        m[r][c] = 1;
    }
}
