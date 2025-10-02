package Loops;
import java.util.Scanner;
public class Java16 {
	public static void multiples(int x,int n)
	{
		for(int i=n;i<=x;i=i+n)      //for(i=1;i<=30;i++)
		{
			if(i%n==0)              //when used for condition if condition is not required
			{	
				System.out.println(i);
			}			
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int x=scan.nextInt();
		int n=scan.nextInt();
		multiples(x,n);
	}
}
//Two integer x and n.write a program to print all the multiples of n till x
//input:30,10   output:10,20,30
