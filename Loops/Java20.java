package Loops;

import java.util.Scanner;

public class Java20 {
	public static void commonFactors(int n1,int n2)
	{
		for(int i=n1;i>=1;i--)
		{
			if(n1%i==0 && n2%i==0)
			{
				System.out.println(i);
				break;                         // it used to terminate the loop and will print first number
			}
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n1=scan.nextInt();
		int n2=scan.nextInt();
		commonFactors(n1,n2);
	}

	}
//Greatest common divisor    or      Highest common factor


