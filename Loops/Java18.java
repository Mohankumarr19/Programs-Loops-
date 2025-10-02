package Loops;
import java.util.Scanner;
public class Java18 {
	public static void firstNcommonMultiples(int n,int a,int b)
	{
		int count=0;
		for(int i=1;count<n;i++) 
		{
			if(i%a==0 && i%b==0)         //i=(a>b)? a:b;  ternary operator is used
			{
				System.out.println(i);
				count++;
				
			}
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int a=scan.nextInt();
		int b=scan.nextInt();
		firstNcommonMultiples(n,a,b);
	}
}
//Given three integer n,a and b. write a program to print first n common multiples of a and b till n.
//input:5,2,3    output:6,12,18,24,30

