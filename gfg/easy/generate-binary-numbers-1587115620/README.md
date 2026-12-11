# Generate Binary Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**, generate all  **binary numbers** with decimal values from 1 to n.

 **Examples:** 

```
Input: n = 4
Output: ["1", "10", "11", "100"]
Explanation: Binary numbers from 1 to 4 are 1, 10, 11 and 100.

```

```
Input: n = 6
Output: ["1", "10", "11", "100", "101", "110"]
Explanation: Binary numbers from 1 to 6 are 1, 10, 11, 100, 101 and 110.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T05:55:14.366Z  

```java
class Solution {
    public ArrayList<String> generateBinary(int n) {
        // code here
        ArrayList<String> list = new ArrayList<>();
        
        Queue<String> q = new LinkedList<>();
        
        q.add("1");
        
        for(int i=0;i<n;i++){
            
            String cur = q.poll();
            
            list.add(cur);
            
            q.add(cur+"0");
            q.add(cur+"1");
            
        }
        return list;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/generate-binary-numbers-1587115620/1)