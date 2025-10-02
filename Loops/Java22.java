package Loops;
import java.util.Scanner;
public class Java22 {
	public static int highestCommonFactors(int n1,int n2)
	{
		for(int i=n1;i>=1;i--)
		{
			if(n1%i==0 && n2%i==0)
			{
				return i;           
			}
		}
		return  -1;		
	}	
	public static int lcm(int n1,int n2)
	{
		int hcf=highestCommonFactors(n1,n2);
		int lcm=n1*n2/hcf;
		return lcm;
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n1=scan.nextInt();
		int n2=scan.nextInt();
		int res=lcm(n1,n2);
		System.out.println(res);
	}
}
//Given two integer n1 and n2. Write a program to print the least common multiples n1 and n2
//input:12 , 18      output=36
