# Count Ways with 3 Moves

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A child is running up a staircase with n steps and can hop either 1 step, 2 steps, or 3 steps at a time. Return the of count how many possible ways the child can run up the stairs.

 **Examples:** 

```
Input: n = 3
Output: 4
Explanation: The following are 4 different ways
1 step + 1 step + 1 step 
1 step + 2 steps 
2 steps + 1 step 
3 steps
``` ```
Input: n = 4
Output: 7
Explanation: Below are the 7 ways to reach 4th step:
1 step + 1 step + 1 step + 1 step
1 step + 2 steps + 1 step
2 step + 1 step + 1 step
1 step + 1 step + 2 steps
2 steps + 2 steps
3 steps + 1 step
1 step + 3 steps
``` ```
Input: n = 1
Output: 1
```

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T04:52:43.919Z  

```java
class Solution {
    static int countWays(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        if (n == 3) return 4;

        int pre3 = 1; 
        int pre2 = 2;
        int pre1 = 4; 

        for (int i = 4; i <= n; i++) {
            int curr = pre1 + pre2 + pre3;
            pre3 = pre2;
            pre2 = pre1;
            pre1 = curr;
        }

        return pre1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-number-of-hops-1587115620/1)