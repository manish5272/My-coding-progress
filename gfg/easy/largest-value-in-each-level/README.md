# Largest Value of Every Level

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary tree **root[]**, find the largest values of all levels.

 **Examples:** 

```
Input: root[] = [1, 2, 3]

Output: [1, 3]
Explanation: There are two levels in the tree :
1. [1], max = 1
2. [2, 3], max = 3
``` ```
Input: root[] = [4, 9, 2, 3, 5, 7]

Output: [4, 9, 7]
Explanation: There are three levels in the tree:
1. [4], max = 4
2. [9, 2], max = 9
3. [3, 5, 7], max = 7
```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T10:55:58.629Z  

```java
/* Binary Tree Node Structure
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
*/

class Solution {
    public ArrayList<Integer> largestValues(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        
         if(root == null){
             return list;
         }
         
         
         Queue<Node> q = new LinkedList<>();
         q.offer(root);
         
         while(!q.isEmpty()){
             
             int LevelSize = q.size();
             int LevelMax = Integer.MIN_VALUE;
             
             for(int i=0;i<LevelSize;i++){
                 Node curr = q.poll();
                 LevelMax = Math.max(LevelMax,curr.data);
                 
                 if(curr.left != null){
                     q.offer(curr.left);
                 }
                 if(curr.right != null){
                     q.offer(curr.right);
                 }
                 
             }
             list.add(LevelMax);
             
         }
         return list;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-value-in-each-level/1)