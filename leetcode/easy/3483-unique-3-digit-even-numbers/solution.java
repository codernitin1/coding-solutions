import java.util.*;

class Solution {
    public int totalNumbers(int[] digits) {
        Set<Integer> st = new HashSet<>();
        boolean[] vis = new boolean[digits.length];

        solve(0, 0, digits, vis, st);
        return st.size();
    }

    private void solve(int count, int n, int[] digits, boolean[] vis, Set<Integer> st) {
        if (count == 3) {
            if (n >= 100 && n % 2 == 0) {
                st.add(n);
            }
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            if (vis[i]==false) {
                vis[i] = true;
                solve(count + 1, n * 10 + digits[i], digits, vis, st);
                vis[i] = false;
            }
        }
    }
}