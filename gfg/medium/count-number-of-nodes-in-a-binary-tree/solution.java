class Solution {

    public int countNodes(Node root) {
        // code here
        Queue<Node> q = new LinkedList<>();
        int count =0;
        if(root == null){
            return 0;
        }
        
        q.offer(root);
        count++;
        while(!q.isEmpty()){
            Node curr = q.poll();
            count++;
            
            
            if(curr.left != null){
                q.offer(curr.left);
            }
            if(curr.right != null){
                q.offer(curr.right);
            }
        }
        
        return count-1;
        
    }
}