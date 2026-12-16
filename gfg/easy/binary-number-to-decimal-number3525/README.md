# Binary to Decimal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **b** representing a binary number, return its decimal equivalent as an integer.

 **Examples:** 

```
Input : b = 111
Output : 7
Explanation : The decimal equivalent of the binary number 111 is 22 + 21 + 20 = 7.
``` ```
Input : b = 1010
Output : 10
Explanation : The decimal equivalent of the binary number 1010 is 23 + 21 = 10.
``` ```
Input: b = 100001
Output: 33
Explanation : The decimal equivalent of the binary number 100001 is 25 + 20 = 33.
```

 **Constraints:** 1 <= number of bits in binary number  <= 16

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-16T16:19:24.896Z  

```java
class Solution {
    public int binaryToDecimal(String b) {
        // code here
        
        
        long n = Long.parseLong(b);
        int ans=0;
        int i=0;
        while(n >0){
            long lastdigit = n % 10;
            ans = (int)ans + (int)(lastdigit * Math.pow(2,i));
            i++;
            n = n /10;
        }
        
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/binary-number-to-decimal-number3525/1)