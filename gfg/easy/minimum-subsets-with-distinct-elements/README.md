# Minimum Subsets with Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array **arr[]**, divide its elements into minimum number of subsets such that no subset contains duplicate elements.

### Examples:
```
Input: arr[] = [1, 2, 3, 4]
Output: 1
Explanation: All elements are distinct, so the entire array can be placed in a single subset: [1, 2, 3, 4].
``` ```
Input: arr[] = [1, 2, 3, 3]
Output: 2
Explanation: Since the element 3 appears twice, at least two subsets are required. We can partition the array into two subsets [1, 2, 3] and [3] or [1, 3] and [2, 3] such that both subsets have distinct elements.
```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T17:41:27.414Z  

```java
class Solution {
    public int minSubsets(int[] arr) {
        // code here
        int maxcount =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            
            
            int cur = arr[i];
            map.put(cur,map.getOrDefault(cur,0)+1);
            maxcount = Math.max(map.get(cur),maxcount);
            
        }
        return maxcount;
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1)