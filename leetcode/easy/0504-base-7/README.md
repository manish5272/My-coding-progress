# Base 7

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `num`, return *a string of its **base 7** representation*.

 

Original
Java
 **Example 1:** 

```
Input: num = 100
Output: "202"

```

 **Example 2:** 

```
Input: num = -7
Output: "-10"

```

 

 **Constraints:** 

- `-107 <= num <= 107`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 92.49%)  
**Memory:** 42.5 MB (beats 23.17%)  
**Submitted:** 2026-12-17T16:36:51.845Z  

```java
class Solution {
    public String convertToBase7(int num) {
       long n = num;
        boolean isNegative=false;


        if(n==0){
            return "0";
        }

       if(n<0){
         isNegative=true;
          n = Math.abs((long)num);
       }
        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            sb.append(n % 7);
            n /= 7;
        }

        if (isNegative) {
            sb.append('-');
        }

        return sb.reverse().toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/base-7/)