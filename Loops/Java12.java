package Loops;
import java.util.Scanner;
public class Java12 {
	public static String checkPrime(int n)
	{
		if(n<=1)
		{
			return "Not prime";
		}
		int i;
		for(i=2;i*i<=n;i++)
		{
			if(n%i==0)
			{
				return "Not prime";
			}
		}
		return "Prime";			
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		String res = checkPrime(n);
		System.out.println(res);
	}
}
//Simplify the program in efficiency way to reduce code  square root i*i=n
