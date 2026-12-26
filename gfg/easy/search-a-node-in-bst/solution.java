/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public boolean search(Node root, int key) {
        // code here
        if(root == null){
            return false;
        }
        
        if(root.data == key){
            return true;
        }
        Node curr = root;
        boolean ans = false;
        while(curr != null){
            
           if (key == curr.data) {
                           return true;
                       } else if (key > curr.data) {
                           curr = curr.right;
                       } else {
                           curr = curr.left;
                       }
            
            
        }
        return false;
    }
}