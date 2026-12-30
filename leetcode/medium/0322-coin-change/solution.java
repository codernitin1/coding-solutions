import java.util.Arrays;

class Solution {
    public int solve(int i, int amount, int[] coins, int n, int[][] dp) {
        if (amount == 0) return 0;
        if (amount < 0 || i >= n) return Integer.MAX_VALUE;
        if (dp[i][amount] != -1) return dp[i][amount];

        int pick = solve(i, amount - coins[i], coins, n, dp);
        if (pick != Integer.MAX_VALUE) pick += 1;

        int notPick = solve(i + 1, amount, coins, n, dp);

        return dp[i][amount] = Math.min(pick, notPick);
    }

    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int i=0;i<n;i++) {
            Arrays.fill(dp[i], -1);
        }

        int ans = solve(0, amount, coins, n, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}