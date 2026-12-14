class Solution {
    static String decToBinary(int n) {
        
        String ans ="";
        while(n>0){
            ans = ans + n%2;
            n=n/2;
        }
        StringBuilder sb = new StringBuilder(ans);
        
        return sb.reverse().toString();
        
    }
}