# Convert a Number to Hexadecimal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 32-bit integer `num`, return  *a string representing its hexadecimal representation*. For negative integers, two’s complement method is used.

All the letters in the answer string should be lowercase characters, and there should not be any leading zeros in the answer except for the zero itself.

 **Note:** You are not allowed to use any built-in library method to directly solve this problem.

 

Original
Java
 **Example 1:** 

```
Input: num = 26
Output: "1a"

```

 **Example 2:** 

```
Input: num = -1
Output: "ffffffff"

```

 

 **Constraints:** 

- -231 <= num <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.2 MB (beats 23.48%)  
**Submitted:** 2026-12-15T16:03:32.700Z  

```java
class Solution {
    public String toHex(int num) {

        if(num == 0){
            return "0";
        }
        
        char[] hexChars = "0123456789abcdef".toCharArray();
        long n = num & 0xffffffffL;
        StringBuilder sb = new StringBuilder();

        
        while(n > 0){
            int rem = (int)(n % 16);
            sb.append(hexChars[rem]);
            n= n / 16;             
        }
        

        return sb.reverse().toString();
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/convert-a-number-to-hexadecimal/)