/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public Node findLCA(Node root, Node n1, Node n2) {
        // code here
        List<Node> path1 = new ArrayList<>();
        List<Node> path2 = new ArrayList<>();
        
        if(!findPath(root,n1.data,path1) || !findPath(root,n2.data,path2)){
            return null;
        }
        
        Node lca = null;
        
        int i=0;
        
        while(i<path1.size() && i < path2.size()){
            if(path1.get(i).data == path2.get(i).data){
                lca = path1.get(i);
            }
            else{
                break;
            }
            i++;
        }
        return lca;
    }
        
        
        public boolean findPath(Node node, int target, List<Node> path) {
                if (node == null) {
                    return false;
                }

                path.add(node);

                if (node.data == target) {
                    return true;
                }

                if (findPath(node.left, target, path) || findPath(node.right, target, path)) {
                    return true;
                }

                // Backtrack if target isn't in either subtree
                path.remove(path.size() - 1);
                return false;
            
            
        }
        
        
        
        
        
        
        
    
}