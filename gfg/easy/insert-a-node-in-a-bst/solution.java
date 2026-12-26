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
