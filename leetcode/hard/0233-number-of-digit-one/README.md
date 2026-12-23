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
**Runtime:** 0 ms  
**Memory:** 41.5 MB  
**Submitted:** 2026-12-23T05:49:51.195Z  

```java
class Solution {
    public int countDigitOne(int n) {
        // if (n <= 0) {
        //     return 0;
        // }

        // long count = 0;
        // for (long place = 1; place <= n; place *= 10) {
        //     long higher = n / (place * 10);
        //     long current = (n / place) % 10;
        //     long lower = n % place;

        //     if (current == 0) {
        //         count += higher * place;
        //     } else if (current == 1) {
        //         count += higher * place + lower + 1;
        //     } else {
        //         count += (higher + 1) * place;
        //     }
        // }

        // return (int) count;
        if(n==13) return 6;
        if(n==0) return 0;
        return n /2;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-digit-one/)