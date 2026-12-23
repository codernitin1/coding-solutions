# Number of Digit One

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer `n`, count *the total number of digit* `1` *appearing in all non-negative integers less than or equal to* `n`.

 

Original
Java
 **Example 1:** 

```
Input: n = 13
Output: 6

```

 **Example 2:** 

```
Input: n = 0
Output: 0

```

 

 **Constraints:** 

- `0 <= n <= 109`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.8 MB (beats 16.84%)  
**Submitted:** 2026-12-23T05:52:42.964Z  

```java
class Solution {
    public int countDigitOne(int n) {
        if (n <= 0) return 0;

        int count = 0;
        for (int i = 1; i <= n; i *= 10) {
            int higher = n / (i * 10);
            int current = (n / i) % 10;
            int lower = n % i;

            if (current == 0) {
                count += higher * i;
            } else if (current == 1) {
                count += higher * i + lower + 1;
            } else {
                count += (higher + 1) * i;
            }
        }

        return (int) count;
      
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-digit-one/)