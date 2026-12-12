package Basic_Java_Coding.Number_Logic;

public class Check_Whether_a_Number_Is_a_Palindrome {
    public static void main(String args[]){
        int n = 1221;
        int n1 = n;

        int rev=0;

        while(n1>0){
            int lastdigit = n1 % 10;
            rev = rev * 10 + lastdigit;
            n1=n1/10;
        }

        if(n == rev){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
    
}
