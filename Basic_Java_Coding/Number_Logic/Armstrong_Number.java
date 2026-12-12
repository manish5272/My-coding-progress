package Basic_Java_Coding.Number_Logic;
import java.util.Math.*;

public class Armstrong_Number {
    public static void main(String args[]){
    int   n = 7;
    int org = n;
    int power = String.valueOf(n).length();
    int sum =0;
    while(n>0){
        int lastdigit = n % 10;
        sum = (int) (sum + Math.pow(lastdigit,power));
        n = n/10;
    }

    if(sum==org){
        System.out.println(true);

    }
    else{
        System.out.println(false);
    }
    
}}
