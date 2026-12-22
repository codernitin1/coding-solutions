# Longest Common Prefix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

 

Original
Java
 **Example 1:** 

```
Input:
String[] strs = new String[]{"flower", "flow", "flight"};
Output: "fl"

```

 **Example 2:** 

```
Input:
String[] strs = new String[]{"dog", "racecar", "car"};
Output: ""
Explanation: There is no common prefix among the input strings.

```

 

 **Constraints:** 

- `1 <= strs.length <= 200`
- `0 <= strs[i].length <= 200`
- `strs[i]` consists of only lowercase English letters if it is non-empty.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.7 MB (beats 44.84%)  
**Submitted:** 2026-12-22T03:54:00.317Z  

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String st = strs[0];
        
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(st) != 0) {
                st = st.substring(0, st.length() - 1);
            }
        }
        return st;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/longest-common-prefix/)