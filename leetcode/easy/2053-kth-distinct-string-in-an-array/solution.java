class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();

        for(int i=0;i<arr.length;i++){
            String curr = arr[i];
            map.put(curr,map.getOrDefault(curr,0)+1);
        }

        for(Map.Entry<String,Integer> entry : map.entrySet()){
            
            if(entry.getValue() == 1){
                k--;
                if(k==0){
                    return entry.getKey();
                }
            }

        }
        return "";
    }
}