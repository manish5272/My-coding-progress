# Search in BST

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a Binary Search Tree and a node value key, return true if the node with value key is present in the BST; otherwise, return false.

 **Examples:** 

```
Input: root = [6, 2, 8, N, N, 7, 9], key = 8
    
Output: true
Explanation: 8 is present in the BST as right child of root.
``` ```
Input: root = [16, 12, 18, 10, N, 17, 19], key = 14
    
Output: false
Explanation: 14 is not present in the BST
```

 **Constraints:** 1 ≤ number of nodes ≤ 3*104 1 ≤ node->data, key ≤ 109

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T11:34:53.530Z  

```java
/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public boolean search(Node root, int key) {
        // code here
        if(root == null){
            return false;
        }
        
        if(root.data == key){
            return true;
        }
        Node curr = root;
        boolean ans = false;
        while(curr != null){
            
           if (key == curr.data) {
                           return true;
                       } else if (key > curr.data) {
                           curr = curr.right;
                       } else {
                           curr = curr.left;
                       }
            
            
        }
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-a-node-in-bst/1)