# Coin Change

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return the **fewest** number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

You may assume that you have an infinite number of each kind of coin.

 

Original
Java
 **Example 1:** 

```
Input: coins = [1,2,5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1

```

 **Example 2:** 

```
Input: coins = [2], amount = 3
Output: -1

```

 **Example 3:** 

```
Input: coins = [1], amount = 0
Output: 0

```

 

 **Constraints:** 

- `1 <= coins.length <= 12`
- `1 <= coins[i] <= 231 - 1`
- `0 <= amount <= 104`

## Solution

**Language:** Java  
**Runtime:** 43 ms (beats 6.90%)  
**Memory:** 47.3 MB (beats 14.93%)  
**Submitted:** 2026-12-30T07:21:35.098Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/coin-change/)