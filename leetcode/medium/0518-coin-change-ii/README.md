# Coin Change II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money.

Return *the number of combinations that make up that amount*. If that amount of money cannot be made up by any combination of the coins, return `0`.

You may assume that you have an infinite number of each kind of coin.

The **final** answer is **guaranteed** to fit into a signed **32-bit** integer.

 

Original
Java
 **Example 1:** 

```
Input: amount = 5, coins = [1,2,5]
Output: 4
Explanation: there are four ways to make up the amount:
5=5
5=2+2+1
5=2+1+1+1
5=1+1+1+1+1

```

 **Example 2:** 

```
Input: amount = 3, coins = [2]
Output: 0
Explanation: the amount of 3 cannot be made up just with coins of 2.

```

 **Example 3:** 

```
Input: amount = 10, coins = [10]
Output: 1

```

 

 **Constraints:** 

- `1 <= coins.length <= 300`
- `1 <= coins[i] <= 5000`
- All the values of `coins` are **unique**.
- `0 <= amount <= 5000`

## Solution

**Language:** Java  
**Runtime:** 32 ms (beats 12.64%)  
**Memory:** 57 MB (beats 16.36%)  
**Submitted:** 2026-12-30T07:32:58.239Z  

```java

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
```

---

[View on LeetCode](https://leetcode.com/problems/coin-change-ii/)