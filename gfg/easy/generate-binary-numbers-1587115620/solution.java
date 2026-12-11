class Solution {
    public ArrayList<String> generateBinary(int n) {
        // code here
        ArrayList<String> list = new ArrayList<>();
        
        Queue<String> q = new LinkedList<>();
        
        q.add("1");
        
        for(int i=0;i<n;i++){
            
            String cur = q.poll();
            
            list.add(cur);
            
            q.add(cur+"0");
            q.add(cur+"1");
            
        }
        return list;
    }
}
