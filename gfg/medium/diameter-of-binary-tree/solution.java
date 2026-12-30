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