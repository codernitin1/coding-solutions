# Target Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums` and an integer `target`.

You want to build an **expression** out of nums by adding one of the symbols `'+'` and `'-'` before each integer in nums and then concatenate all the integers.

- For example, if `nums = [2, 1]`, you can add a `'+'` before `2` and a `'-'` before `1` and concatenate them to build the expression `"+2-1"`.

Return the number of different **expressions** that you can build, which evaluates to `target`.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,1,1], target = 3
Output: 5
Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
-1 + 1 + 1 + 1 + 1 = 3
+1 - 1 + 1 + 1 + 1 = 3
+1 + 1 - 1 + 1 + 1 = 3
+1 + 1 + 1 - 1 + 1 = 3
+1 + 1 + 1 + 1 - 1 = 3

```

 **Example 2:** 

```
Input: nums = [1], target = 1
Output: 1

```

 

 **Constraints:** 

- `1 <= nums.length <= 20`
- `0 <= nums[i] <= 1000`
- `0 <= sum(nums[i]) <= 1000`
- `-1000 <= target <= 1000`

## Solution

**Language:** Java  
**Runtime:** 639 ms (beats 11.59%)  
**Memory:** 42.7 MB (beats 56.79%)  
**Submitted:** 2026-12-22T04:23:06.383Z  

```java
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(0, 0, nums, target);
    }

    private int solve(int cs, int i, int[] nums, int target) {
        if (i == nums.length) {
            if (cs == target) {
                return 1;
            } else {
                return 0;
            }
        }
        int op1 = solve(cs + nums[i], i + 1, nums, target);
        int op2 = solve(cs - nums[i], i + 1, nums, target);

        return op1 + op2;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/target-sum/)