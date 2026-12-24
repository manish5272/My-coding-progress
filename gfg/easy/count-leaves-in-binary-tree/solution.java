/* Binary Tree node Structure 
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}*/

class Solution {
    int countLeaves(Node node) {
        // code here 
        int[] count = new int[1];
        
        if(node == null){
            return 0;
        }
        
        countLeaf(node,count);
        
        return count[0];
    }
    
    public void countLeaf(Node node,int[] count){
        
        if(node == null){
            return;
        }
        
        if(node.left == null && node.right == null){
            count[0]++;
        }
        
        
        
        countLeaf(node.left,count);
        countLeaf(node.right,count);
        
    }
}