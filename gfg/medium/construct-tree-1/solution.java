/* Structure of a Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    static int preIndex;
    public static Node buildTree(int inorder[], int preorder[]) {
        // code here
        HashMap<Integer,Integer> inorderMap = new HashMap<>();
        
        for(int i=0;i<inorder.length;i++){
            inorderMap.put(inorder[i],i);
        }
        preIndex =0;
        
        return build(preorder, 0,inorder.length-1,inorderMap);
        
    }
    
    private static Node build(int[] preorder, int inStart,int inEnd, HashMap<Integer,Integer> inorderMap){
        
        if(inStart > inEnd){
            return null;
        }
        
        int rootVal = preorder[preIndex++];
        Node root = new Node(rootVal);
        
        int inIndex = inorderMap.get(rootVal);
        
        
        root.left = build(preorder,inStart,inIndex - 1,inorderMap);
        root.right = build(preorder,inIndex + 1, inEnd , inorderMap);
        
        return root;
    
        
        
    }
}