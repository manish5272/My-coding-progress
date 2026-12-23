# Second Largest

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of positive integers **arr[]**, return the second largest element from the array. If the second largest element doesn't exist then return -1 **.** 

 **Note:** The second largest element should not be equal to the largest element.

 **Examples:** 

```
Input: arr[] = [12, 35, 1, 10, 34, 1]
Output: 34
Explanation: The largest element of the array is 35 and the second largest element is 34.
``` ```
Input: arr[] = [10, 5, 10]
Output: 5
Explanation: The largest element of the array is 10 and the second largest element is 5.
``` ```
Input: arr[] = [10, 10, 10]
Output: -1
Explanation: The largest element of the array is 10 and the second largest element does not exist.
```

## Solution

**Language:** Java  
**Runtime:** 0.85 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T11:50:22.807Z  

```java
class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        
        int first_max = -1;
        int second_max = -1;
        for(int i=0;i<arr.length;i++){
            
            if(arr[i] > first_max){
                second_max = first_max;
                first_max = arr[i];
            }
            else if(arr[i] > second_max && arr[i] < first_max){
                second_max = arr[i];
            }
            
        }
        return second_max;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/second-largest3735/1)