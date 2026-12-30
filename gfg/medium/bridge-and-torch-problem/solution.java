class Solution {
    public int minTime(int[] times) {
        // code here
        int n=times.length;
        
        if(n==0) return 0;
        if(n==1) return times[0];
        if(n==2) return Math.max(times[0],times[1]);
        
        
        Arrays.sort(times);
        
        int total = 0;
        int rem = n;
        
        while(rem >3){
            int option1= 2 * times[0] + times[rem-1] + times[rem - 2];
            int option2 = times[0] + 2*times[1] + times[rem-1];
            total += Math.min(option1,option2);
            rem = rem -2;
        }
        
        if(rem == 3){
            total = total + times[0] + times[1] + times[2];
            
        }
        else{
            total = total + times[1];
        }
        return total;
    }
}