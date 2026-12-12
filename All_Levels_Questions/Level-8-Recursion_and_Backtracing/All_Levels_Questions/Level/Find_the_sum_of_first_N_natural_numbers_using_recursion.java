


public class Find_the_sum_of_first_N_natural_numbers_using_recursion {

    

    public static void main(String args[]){

        int result = sumOfn(5);
        
        System.out.println(result);

    }

    public static int sumOfn(int n){
        
       

        if(n==0)
            return 0;
        
        return n + sumOfn(n-1);
        
    }
    
}
