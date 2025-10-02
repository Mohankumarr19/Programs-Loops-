package Loops;
import java.util.Scanner;
public class Java10 {
		public static void checkPrime(int n)
	{
		int count=0;
		int i;
		for(i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Prime number");
		}
		else
		{
			System.out.println("Not prime number");
		}				
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		checkPrime(n);
	}
}
//Check is given number is prime or not
