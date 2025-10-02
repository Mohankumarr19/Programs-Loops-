package Loops;
import java.util.Scanner;
public class Java15 {
	public static boolean checkPrime(int n)
	{
		for(int i=2;i*i<=n;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		}
		return true;
	}
	 public static void firstNPrime(int n)
	 {
		 int count=0;
		 for(int i=2;count<n;i++)         //count=1 and condition count<=n same output
			                              //count=0 and condition count<=n we got 6 output instead of 5 output
		 {
			 if(checkPrime(i))
			 {
				 System.out.print(i+" ");
				 count++;
			 }
		 }
	 }
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		firstNPrime(n);		
	}
}
//Print first n prime numbers input=5 and count first five prime numbers output=2,3,5,7,11
