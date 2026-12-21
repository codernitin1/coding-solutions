class Solution {
    int count = 0;
    String ans = "";

    public String getPermutation(int n, int k) {
        solve(n, k, "");
        return ans;
    }

    void solve(int n, int k, String cur) {
        if (cur.length() == n) {
            if (++count == k) ans = cur;
            return;
        }
        for (int i = 1; i <= n; i++) {
            if (!cur.contains("" + i)) {
                solve(n, k, cur + i);
            }
        }
    }
}
