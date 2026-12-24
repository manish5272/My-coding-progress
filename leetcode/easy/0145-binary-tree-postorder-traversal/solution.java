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
    public List<Integer> postorderTraversal(TreeNode root) {
        
        ArrayList<Integer> list = new ArrayList<>();

        postOrder(root,list);
        Collections.reverse(list);

        return list;
    }

    protected void postOrder(TreeNode node,List<Integer> list){

        if(node == null){
            return;
        }

        list.add(node.val);
        postOrder(node.right,list);
        postOrder(node.left,list);
    }
}