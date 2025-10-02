package Loops;
import java.util.Scanner;
public class Java13 {
	public static boolean checkPrime(int n)
	{
		if(n<=1)
		{
			return false;
		}
		int i;
		for(i=2;i*i<=n;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		}
		return true;			
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		boolean res = checkPrime(n);
		System.out.println(res);
		
	}
}
//instead of use prime and not prime use true and false and data type should be boolean
