class Solution {
    public static int[] lcmAndGcd(int a, int b) {
        // code here
        int mul = a*b;
        int[] ans = new int[2];
        while(a != 0 && b != 0){
            
            if(a>b){
                a = a%b;
            }
            else{
                b = b%a;
            }
        }
        
        ans[1]=Math.max(a,b);
        
        int lcm = mul / ans[1];
        
        ans[0] = lcm;
        
        return ans;
        
        
        
    }
}