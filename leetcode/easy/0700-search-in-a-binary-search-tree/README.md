# Search in a Binary Search Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the `root` of a binary search tree (BST) and an integer `val`.

Find the node in the BST that the node's value equals `val` and return the subtree rooted with that node. If such a node does not exist, return `null`.

 

 **Example 1:** 

```
Input: root = [4,2,7,1,3], val = 2
Output: [2,1,3]

```

 **Example 2:** 

```
Input: root = [4,2,7,1,3], val = 5
Output: []

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range `[1, 5000]`.
- `1 <= Node.val <= 107`
- `root` is a binary search tree.
- `1 <= val <= 107`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 0.99%)  
**Memory:** 47 MB (beats 6.68%)  
**Submitted:** 2026-12-26T11:05:18.846Z  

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
    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null){
            return null;
        }

        Queue<TreeNode> q= new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty()){

            TreeNode curr = q.poll();

            if(curr.val == val){
                return curr;
            }

            if(curr.left != null){
                q.offer(curr.left);
            }
            if(curr.right != null){
                q.offer(curr.right);
            }


        }
        return null;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-in-a-binary-search-tree/)