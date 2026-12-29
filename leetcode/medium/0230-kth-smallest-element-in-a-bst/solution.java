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