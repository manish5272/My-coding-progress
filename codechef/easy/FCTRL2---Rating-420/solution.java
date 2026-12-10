import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int t = sc.nextInt();
		
		while(t-- > 0){
		    int n = sc.nextInt();
		    
		    BigInteger fact = BigInteger.ONE;
		    
		    for(int i=1;i<=n;i++){
		        fact = fact.multiply(BigInteger.valueOf(i));
		    }
		    
		    System.out.println(fact);
		}
		
		
		

	}
}
