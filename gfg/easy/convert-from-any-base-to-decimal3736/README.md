# Given Base to Decimal Conversion

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **n** and its base **b**, convert it to decimal. The base of number can be anything such that all digits can be represented using 0 to 9 and A to Z. Value of A is 10, value of B is 11 and so on.

 **Examples:** 

```
Input: b = 2, n = "1100"
Output: 12
Explanation: It is a binary number whose decimal equivalent is 12.
``` ```
Input: b = 16, n = "A"
Output: 10
Explanation: It's a hexadecimal number whose decimal equivalent is 10.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T16:12:46.936Z  

```java
class Solution {
    public int decimalEquivalent(String s, int b) {
        // code here
        int n = Integer.parseInt(s,b);
        
        return n;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/convert-from-any-base-to-decimal3736/1)