# LCM And GCD

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers a and b, You have to compute their LCM and GCD and return an array containing their LCM and GCD.

 **Examples:** 

```
Input: a = 5, b = 10
Output: [10, 5]
Explanation: LCM of 5 and 10 is 10, while their GCD is 5.
```

```
Input: a = 14, b = 8
Output: [56, 2]
Explanation: LCM of 14 and 8 is 56, while their GCD is 2.

```

```
Input: a = 1, b = 1
Output: [1, 1]
Explanation: LCM of 1 and 1 is 1, while their GCD is 1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T15:53:39.473Z  

```java
class Solution {
    public static int[] lcmAndGcd(int a, int b) {
        // code here
        int mul = a*b;
        int[] ans = new int[2];
        while(a != 0 && b != 0){
            
            if(a>b){
                a = a%b;
            }
            else{
                b = b%a;
            }
        }
        
        ans[1]=Math.max(a,b);
        
        int lcm = mul / ans[1];
        
        ans[0] = lcm;
        
        return ans;
        
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lcm-and-gcd4516/1)