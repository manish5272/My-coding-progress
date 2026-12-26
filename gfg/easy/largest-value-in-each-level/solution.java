/* Binary Tree Node Structure
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left=null;
        right=null;
    }
}
*/

class Solution {
    public ArrayList<Integer> largestValues(Node root) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        
         if(root == null){
             return list;
         }
         
         
         Queue<Node> q = new LinkedList<>();
         q.offer(root);
         
         while(!q.isEmpty()){
             
             int LevelSize = q.size();
             int LevelMax = Integer.MIN_VALUE;
             
             for(int i=0;i<LevelSize;i++){
                 Node curr = q.poll();
                 LevelMax = Math.max(LevelMax,curr.data);
                 
                 if(curr.left != null){
                     q.offer(curr.left);
                 }
                 if(curr.right != null){
                     q.offer(curr.right);
                 }
                 
             }
             list.add(LevelMax);
             
         }
         return list;
    }
}