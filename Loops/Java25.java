package Loops;

import java.util.Scanner;

public class Java25 {
	
	public static int sumOfDigits(int n)
	{
		int rem=0,sum=0;
		while(n>0)
		{
			rem=n%10;
			sum=sum+rem;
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
//Given integer n.write a program to print sum of all digits in n
