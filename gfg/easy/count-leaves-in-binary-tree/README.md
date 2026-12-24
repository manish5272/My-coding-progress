# Count Leaves in Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Binary Tree, you need to count leaves in it. 

 **Examples:** 

```
Input: root[] = [4, 8, 10, 7, 5, 1, 3]

Output: 3
Explanation: Three leaves are 3, 5 and 1.

``` ```
Input: root[] = [50, 30, 70, 20, 40, 60, 80, 65]

Output: 4
Explanation: Four leaves are 20, 40, 65 and 80.

``` ```
Input: root[] = [30, 25, 35, 20, 28, 40, 27] 

Output: 3
Explanation: Three leaves are 20, 27 and 40.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T21:40:11.935Z  

```java
/* Binary Tree node Structure 
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}*/

class Solution {
    int countLeaves(Node node) {
        // code here 
        int[] count = new int[1];
        
        if(node == null){
            return 0;
        }
        
        countLeaf(node,count);
        
        return count[0];
    }
    
    public void countLeaf(Node node,int[] count){
        
        if(node == null){
            return;
        }
        
        if(node.left == null && node.right == null){
            count[0]++;
        }
        
        
        
        countLeaf(node.left,count);
        countLeaf(node.right,count);
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-leaves-in-binary-tree/1)