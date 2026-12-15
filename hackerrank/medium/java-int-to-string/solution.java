import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        String a = String.valueOf(n);
        if(a.length() != 0){
            System.out.println("Good job");
        }
        else{
           System.out.println("Wrong answer");
        }
        
    }
}
