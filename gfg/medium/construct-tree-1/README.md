# Construct Tree from Inorder & Preorder

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two arrays representing the **inorder** and **preorder** traversals of a binary tree, construct the binary tree and return its **root**.

 **Note:** The inorder and preorder traversals contain unique values, and every value present in the preorder traversal is also found in the inorder traversal.  

 **Examples:** 

```
Input: inorder[] = [3, 1, 4, 0, 5, 2], preorder[] = [0, 1, 3, 4, 2, 5]
Output: [0, 1, 2, 3, 4, 5]
Explanation: The tree will look like

``` ```
Input: inorder[] = [2, 5, 4, 1, 3], preorder[] = [1, 4, 5, 2, 3]
Output: [1, 4, 3, 5, N, N, N, 2]
Explanation: The tree will look like

```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T18:08:48.067Z  

```java
/* Structure of a Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    static int preIndex;
    public static Node buildTree(int inorder[], int preorder[]) {
        // code here
        HashMap<Integer,Integer> inorderMap = new HashMap<>();
        
        for(int i=0;i<inorder.length;i++){
            inorderMap.put(inorder[i],i);
        }
        preIndex =0;
        
        return build(preorder, 0,inorder.length-1,inorderMap);
        
    }
    
    private static Node build(int[] preorder, int inStart,int inEnd, HashMap<Integer,Integer> inorderMap){
        
        if(inStart > inEnd){
            return null;
        }
        
        int rootVal = preorder[preIndex++];
        Node root = new Node(rootVal);
        
        int inIndex = inorderMap.get(rootVal);
        
        
        root.left = build(preorder,inStart,inIndex - 1,inorderMap);
        root.right = build(preorder,inIndex + 1, inEnd , inorderMap);
        
        return root;
    
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/construct-tree-1/1)