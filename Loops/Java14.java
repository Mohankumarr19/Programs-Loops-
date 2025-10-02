package Loops;
import java.util.Scanner;
public class Java14 {
		public static boolean checkPrime(int n)
	{
		for(int i=2;i*i<=n;i++)
		{
			if(n%i==0)
			{
				return  false;
			}
		}
		return true;
	}
		
	public static void printBetweenNM(int n,int m)
	{
		for(int i=n;i<=m;i++)
		{
			if(checkPrime(i))
			{
				System.out.print(i+" ");
			}
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int m=scan.nextInt();
		printBetweenNM(n,m);		
	}
}
// Print the prime numbers between n and m(2 range 10)2,3,5,7
