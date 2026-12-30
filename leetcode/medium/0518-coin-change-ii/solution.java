
class Solution {
    private int solve(int i, int amount, int[] coins, int n, int[][] dp) {
        if (amount == 0) return 1;
        if (amount < 0 || i >= n) return 0;
        if (dp[i][amount] != -1) return dp[i][amount];

        int pick = solve(i, amount - coins[i], coins, n, dp);
        int notPick = solve(i + 1, amount, coins, n, dp);

        return dp[i][amount] = pick + notPick;
    }

    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int i=0;i<n;i++) {
            Arrays.fill(dp[i], -1);
        }
        return solve(0, amount, coins, n, dp);
    }
}