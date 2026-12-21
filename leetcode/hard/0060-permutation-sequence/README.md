# Permutation Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The set `[1, 2, 3,..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

- `"123"`
- `"132"`
- `"213"`
- `"231"`
- `"312"`
- `"321"`

Given `n` and `k`, return the `kth` permutation sequence.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 3
Output: "213"

```

 **Example 2:** 

```
Input: n = 4, k = 9
Output: "2314"

```

 **Example 3:** 

```
Input: n = 3, k = 1
Output: "123"

```

 

 **Constraints:** 

- `1 <= n <= 9`
- `1 <= k <= n!`

## Solution

**Language:** Java  
**Runtime:** 4 ms  
**Memory:** 41.9 MB  
**Submitted:** 2026-12-21T06:30:27.507Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)