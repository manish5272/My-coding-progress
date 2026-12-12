package Basic_Java_Coding.Number_Logic;

import java.util.ArrayList;
import java.util.Scanner;

public class Fibonacci_series {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n = sc.nextInt();

        int a=0;
        int b=1;

        if(n==0){
            System.out.println(0);
        }
        else if(n==1){
            System.out.println(b);
        }
        else{

            list.add(a);
            list.add(b);
            for(int i=2;i<=n;i++){

                int c= a+b;
                list.add(c);
                a=b;
                b=c;
            }

            System.out.println(list);
        }
    }
    
}
