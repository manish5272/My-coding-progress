# Decimal to Binary

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a decimal integer  **n**, convert it and return its binary equivalent as a string.

 **Examples :** 

```
Input: n = 12
Output: 1100
Explanation: The binary representation of 12 is "1100", since 12 = 1×23 + 1×22 + 0×21 + 0×20
```

```
Input: n = 33
Output: 100001
Explanation: The binary representation of 33 is "100001", since 33 = 1×25 + 0×24 + 0×23 + 0×22 + 0×21 + 1×20

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:22:57.861Z  

```java
class Solution {
    static String decToBinary(int n) {
        
        String ans ="";
        while(n>0){
            ans = ans + n%2;
            n=n/2;
        }
        StringBuilder sb = new StringBuilder(ans);
        
        return sb.reverse().toString();
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/decimal-to-binary-1587115620/1)