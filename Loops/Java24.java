package Loops;

import java.util.Scanner;

public class Java24 {
	public static int  countDigits(int n)
	{
		int count=0;
		while(n>0)
		{
			n=n/10;
			if(n%2==0)   // count even number of digits    if(a%2!=0)count odd numbers of digits
			{
			 count++;
			}
			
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
//ASSIGNMENT ASSIGNMENT ASSIGNMENT ASSIGNMENT ASSIGNMENT ASSIGNMENT ASSIGNMENT 
