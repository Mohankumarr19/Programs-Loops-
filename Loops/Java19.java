package Loops;

import java.util.Scanner;

public class Java19 {
	
	public static void commonFactors(int n1,int n2)
	{
		for(int i=1;i<=n1;i++)
		{
			if(n1%i==0 && n2%i==0)
			{
				System.out.println(i);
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
//Given two integer values n1 and n2. write a program to print all the common factors of both n1 and n2
//input:12 , 18   output:1 2 3 6
