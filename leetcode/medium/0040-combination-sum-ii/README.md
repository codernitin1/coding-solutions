# Combination Sum II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a collection of candidate numbers (`candidates`) and a target number (`target`), find all unique combinations in `candidates` where the candidate numbers sum to `target`.

Each number in `candidates` may only be used **once** in the combination.

 **Note:**  The solution set must not contain duplicate combinations.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [10,1,2,7,6,1,5], target = 8
Output: 
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]

```

 **Example 2:** 

```
Input: candidates = [2,5,2,1,2], target = 5
Output: 
[
[1,2,2],
[5]
]

```

 

 **Constraints:** 

- `1 <= candidates.length <= 100`
- `1 <= candidates[i] <= 50`
- `1 <= target <= 30`

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 99.49%)  
**Memory:** 45 MB (beats 13.75%)  
**Submitted:** 2026-12-28T04:35:10.573Z  

```java
class Solution {
    public void solve(int cp, int target, ArrayList<Integer> temp, int[] arr, List<List<Integer>> ans, int n) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int i = cp; i < n; i++) {
            if (cp != i && arr[i] == arr[i - 1]) continue;
            if (arr[i] > target) break;
            temp.add(arr[i]);
            solve(i + 1, target - arr[i], temp, arr, ans, n);
            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n = candidates.length;
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0, target, new ArrayList<>(), candidates, ans, n);
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum-ii/)