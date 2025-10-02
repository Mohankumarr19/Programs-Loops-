package Loops;
import java.util.Scanner;
public class Java17 {
	
	public static void commonMultiples(int n,int a,int b)
	{
		for(int i=a*b;i<=n;i=i+(a*b))    //for(int i=1;i<=20;i++) 
		{
			if(i%a==0 && i%b==0)         //i=(a>b) ? a:b;  ternary operator is used
			{
				System.out.println(i);
			}
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int a=scan.nextInt();
		int b=scan.nextInt();
		commonMultiples(n,a,b);
	}
}
//Given three integer n,a and b. write a program to print common multiples of a and b till n.
//input:20,2,3    output:6,12,18
