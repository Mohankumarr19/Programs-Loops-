package Loops;

import java.util.Scanner;

public class Java26 {
	public static int sumOfDigits(int n)
	{
		int rem=0,sum=0;
		while(n>0)
		{
			rem=n%10;
			if(n%2==0)
			{
				
				sum=sum+rem;           //sum of all even digits(if(n%2!=0) sum of all odd digits)
			}
			
			n=n/10;
		}
		return sum;
	}	


	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int res=sumOfDigits(n);
		System.out.println(res);

	}

}
