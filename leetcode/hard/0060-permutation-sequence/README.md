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
**Runtime:** 1816 ms (beats 5.01%)  
**Memory:** 46.1 MB (beats 5.12%)  
**Submitted:** 2026-12-21T06:34:14.463Z  

```java
class Solution {
    int count = 0;
    String ans = "";

    public String getPermutation(int n, int k) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }

        Set<Integer> set = new HashSet<>();
        List<Integer> temp = new ArrayList<>();
        solve(nums, k, set, temp);
        return ans;
    }

    private void solve(int[] arr, int k, Set<Integer> set, List<Integer> temp) {
        if (!ans.isEmpty()) return;

        if (temp.size() == arr.length) {
            count++;
            if (count == k) {
                StringBuilder sb = new StringBuilder();
                for (int num : temp) sb.append(num);
                ans = sb.toString();
            }
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!set.contains(arr[i])) {
                temp.add(arr[i]);
                set.add(arr[i]);
                solve(arr, k, set, temp);
                set.remove(arr[i]);
                temp.remove(temp.size() - 1);
            }
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)