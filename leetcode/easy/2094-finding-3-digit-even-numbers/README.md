# Finding 3-Digit Even Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `digits`, where each element is a digit. The array may contain duplicates.

You need to find **all** the **unique** integers that follow the given requirements:

- The integer consists of the **concatenation** of **three** elements from `digits` in **any** arbitrary order.
- The integer does not have **leading zeros**.
- The integer is **even**.

For example, if the given `digits` were `[1, 2, 3]`, integers `132` and `312` follow the requirements.

Return *a **sorted** array of the unique integers.* 

 

Original
Java
 **Example 1:** 

```
Input: digits = [2,1,3,0]
Output: [102,120,130,132,210,230,302,310,312,320]
Explanation: All the possible integers that follow the requirements are in the output array. 
Notice that there are no odd integers or integers with leading zeros.

```

 **Example 2:** 

```
Input: digits = [2,2,8,8,2]
Output: [222,228,282,288,822,828,882]
Explanation: The same digit can be used as many times as it appears in digits. 
In this example, the digit 8 is used twice each time in 288, 828, and 882. 

```

 **Example 3:** 

```
Input: digits = [3,7,5]
Output: []
Explanation: No even integers can be formed using the given digits.

```

 

 **Constraints:** 

- `3 <= digits.length <= 100`
- `0 <= digits[i] <= 9`

## Solution

**Language:** Java  
**Runtime:** 377 ms (beats 34.86%)  
**Memory:** 46.3 MB (beats 48.48%)  
**Submitted:** 2026-12-18T05:41:36.345Z  

```java
import java.util.*;

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> st = new HashSet<>();
        boolean[] vis = new boolean[digits.length];

        solve(0, 0, digits, vis, st);

        int[] ans = new int[st.size()];
        int k = 0;
        for (int it : st) {
            ans[k++] = it;
        }
        Arrays.sort(ans);
        return ans;
    }

    private void solve(int count, int n, int[] digits, boolean[] vis, Set<Integer> st) {
        if (count == 3) {
            if (n>=100 && n % 2 == 0) {
                st.add(n);
            }
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            if(vis[i]==false){
                vis[i]=true;
                solve (count+1,n*10+digits[i],digits,vis,st);
                vis[i]=false;
            }
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/finding-3-digit-even-numbers/)