# Binary Tree Preorder Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the `root` of a binary tree, return *the preorder traversal of its nodes' values*.

 

 **Example 1:** 

 **Input:** root = [1,null,2,3]

 **Output:** [1,2,3]

 **Explanation:** 

 **Example 2:** 

 **Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

 **Output:** [1,2,4,5,6,7,3,8,9]

 **Explanation:** 

 **Example 3:** 

 **Input:** root = []

 **Output:** []

 **Example 4:** 

 **Input:** root = [1]

 **Output:** [1]

 

 **Constraints:** 

- The number of nodes in the tree is in the range `[0, 100]`.
- `-100 <= Node.val <= 100`

 

 **Follow up:** Recursive solution is trivial, could you do it iteratively?

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.8 MB (beats 13.46%)  
**Submitted:** 2026-12-24T18:28:34.048Z  

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        
        List<Integer> list = new ArrayList<>();

        preOrder(root,list);

        return list;
    }

    private void preOrder(TreeNode node,List<Integer> list){
        if(node == null){
            return;
        }

        list.add(node.val);
        preOrder(node.left,list);
        preOrder(node.right,list);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/binary-tree-preorder-traversal/)