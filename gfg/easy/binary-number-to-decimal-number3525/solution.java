class Solution {
    public int binaryToDecimal(String b) {
        // code here
        
        
        long n = Long.parseLong(b);
        int ans=0;
        int i=0;
        while(n >0){
            long lastdigit = n % 10;
            ans = (int)ans + (int)(lastdigit * Math.pow(2,i));
            i++;
            n = n /10;
        }
        
        return ans;
    }
}