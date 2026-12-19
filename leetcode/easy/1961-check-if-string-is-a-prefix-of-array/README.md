# Check If String Is a Prefix of Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s` and an array of strings `words`, determine whether `s` is a **prefix string** of `words`.

A string `s` is a **prefix string** of `words` if `s` can be made by concatenating the first `k` strings in `words` for some **positive** `k` no larger than `words.length`.

Return `true` *if* `s` *is a **prefix string** of* `words` *, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input:
String s = "iloveleetcode";
String[] words = new String[]{"i", "love", "leetcode", "apples"};
Output: true
Explanation:
s can be made by concatenating "i", "love", and "leetcode" together.

```

 **Example 2:** 

```
Input:
String s = "iloveleetcode";
String[] words = new String[]{"apples", "i", "love", "leetcode"};
Output: false
Explanation:
It is impossible to make s using a prefix of arr.
```

 

 **Constraints:** 

- `1 <= words.length <= 100`
- `1 <= words[i].length <= 20`
- `1 <= s.length <= 1000`
- `words[i]` and `s` consist of only lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 30.56%)  
**Memory:** 43.7 MB (beats 18.34%)  
**Submitted:** 2026-12-19T05:41:23.737Z  

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String full = "";

        for (String word : words) {
            full = full + word;
            if (full.equals(s)) {
                return true;
            }
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)