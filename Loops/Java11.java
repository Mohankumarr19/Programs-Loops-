package Loops;

import java.util.Scanner;

public class Java11 {
	public static String checkPrime(int n)
	{
		int i;
		for(i=2;i<=n/2;i++)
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
//Simplify the program in efficiency way to reduce code