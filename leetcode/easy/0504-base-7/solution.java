class Solution {
    public String convertToBase7(int num) {
       long n = num;
        boolean isNegative=false;


        if(n==0){
            return "0";
        }

       if(n<0){
         isNegative=true;
          n = Math.abs((long)num);
       }
        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            sb.append(n % 7);
            n /= 7;
        }

        if (isNegative) {
            sb.append('-');
        }

        return sb.reverse().toString();
    }
}