# Kth Smallest Element in a BST

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `root` of a binary search tree, and an integer `k`, return *the* `kth` *smallest value (**1-indexed**) of all the values of the nodes in the tree*.

 

 **Example 1:** 

```
Input: root = [3,1,4,null,2], k = 1
Output: 1

```

 **Example 2:** 

```
Input: root = [5,3,6,2,4,null,null,1], k = 3
Output: 3

```

 

 **Constraints:** 

- The number of nodes in the tree is `n`.
- `1 <= k <= n <= 104`
- `0 <= Node.val <= 104`

 

 **Follow up:** If the BST is modified often (i.e., we can do insert and delete operations) and you need to find the kth smallest frequently, how would you optimize?

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.7 MB  
**Submitted:** 2026-12-29T16:29:47.460Z  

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

        Queue<TreeNode> q = new LinkedList<>();

    public int kthSmallest(TreeNode root, int k) {

        if(root == null){
            return 0;
        }

        TreeNode curr = root;
        
        q.offer(curr);

        while(!q.isEmpty()){

                curr= q.poll();

                if(curr.val == k){
                    return findCount(curr);
                }
                if(curr.left != null){
                    
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }

        }


        return 0;
        
    }

    protected int findCount(TreeNode node){

        q.clear();

        

        q.offer(node);
        int count =0;
        while(!q.isEmpty()){

           TreeNode curr = q.poll();

            if(curr.left != null){
                count++;
                q.offer(curr.left);
            }
            if(curr.right != null){
                count++;
                q.offer(curr.right);
            }
        }

        return count;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/kth-smallest-element-in-a-bst/)