# Sum of Two Integers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers `a` and `b`, return *the sum of the two integers without using the operators* `+` *and* `-`.

 

Original
Java
 **Example 1:** 

```
Input:
int a = 1;
int b = 2;
Output: 3

```

 **Example 2:** 

```
Input:
int a = 2;
int b = 3;
Output: 5

```

 

 **Constraints:** 

- `-1000 <= a, b <= 1000`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.8 MB (beats 16.13%)  
**Submitted:** 2026-12-23T05:24:51.995Z  

```java
class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; 
            a = a ^ b;       
            b = carry;          
        }
        return a;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-two-integers/)