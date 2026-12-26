# BST Insert

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a **root** of Binary Search Tree (BST) and an integer **key**, insert a new node with value key into the BST. Return the root of the modified tree after the insertion.

 **Note:** If the key is already present in the BST, return the root.

 **Examples :** 

```
Input: root = [2, 1, 3], key = 4

Output: [2, 1, 3, N, N, N, 4]
Explanation: After inserting the node 4, the new tree will be [2, 1, 3, N, N, N, 4].

``` ```
Input: root = [2, 1, 3, N, N, N, 6], key = 4

Output: [2, 1, 3, N, N, N, 6, 4]
Explanation: After inserting the node 4, the new tree will be [2, 1, 3, N, N, N, 6, 4].

```

## Solution

**Language:** Java  
**Runtime:** 0.81 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T20:44:55.886Z  

```java
/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public Node insert(Node root, int key) {
        // code here
        
        if (root == null) {
            return new Node(key);
        }
        
        if(root.data == key){
            return root;
        }
        Node curr = root;
        Node parent = null;
        while(curr != null){
            
            parent = curr;
            
            if(curr.data == key){
                return curr;
            }
            else if(key > curr.data){
                curr = curr.right;
            }
            else if(key < curr.data){
                curr = curr.left;
            }
            
        }
        
        if(parent.data > key){
            parent.left = new Node(key);
            
        }
        else{
            parent.right = new Node(key);
        }
        
        return root;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/insert-a-node-in-a-bst/1)