package Loops;

import java.util.Scanner;

public class Java23 {
	public static int  countDigits(int n)
	{
		int count=0;
		while(n>0)     //for( ;n>0; )
		{
			n=n/10;
			count++;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int res=countDigits(n);
		System.out.println(res);
	}

}
//Given an integer n.  Write a program to count the number of digits in n.
//input:57231   output:5
