# Diameter of Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the **root** of a binary tree, find the diameter of the binary tree. The diameter of a binary tree is defined as the number of edges on the longest path between any two nodes. Note that this path may or may not pass through the root of the tree.

 **Examples:** 

```
Input: root = [1, 2, N, 3, 4]

Output: 2
Explanation: The longest path has 2 edges (node 3 -> node 2 -> node 4).

``` ```
Input: root = [5, 8, 6, 3, 7, 9, N]

Output: 4
Explanation: The longest path has 4 edges (node 3 -> node 8 -> node 5 -> node 6 -> node 9).

```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T15:34:05.061Z  

```java
class Solution {
    private int maxDiameter = 0;

    public int diameter(Node root) {
        maxDiameter = 0; // reset between test cases on GFG
        height(root);
        return maxDiameter;
    }

    private int height(Node node) {
        if (node == null) {
            return -1; // -1 so a single leaf node has height 0 (edges convention)
        }

        int leftH = height(node.left);
        int rightH = height(node.right);

        // Longest path passing through this node
        maxDiameter = Math.max(maxDiameter, leftH + rightH + 2);

        // Height of this node in edges
        return 1 + Math.max(leftH, rightH);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/diameter-of-binary-tree/1)