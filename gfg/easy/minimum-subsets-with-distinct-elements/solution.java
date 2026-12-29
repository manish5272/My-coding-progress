class Solution {
    public int minSubsets(int[] arr) {
        // code here
        int maxcount =0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            
            
            int cur = arr[i];
            map.put(cur,map.getOrDefault(cur,0)+1);
            maxcount = Math.max(map.get(cur),maxcount);
            
        }
        return maxcount;
        
        
    }
}