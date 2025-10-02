package Loops;
import java.util.Scanner;
public class Java28 {	
	public static int countDigits(int n)
	{
		int count=0;
		while(n>0)
		{
			n=n/10;
			count++;			
		}
		return count;
	}	
	public static void armstrongNumber(int n)
	{
		int arm=0,last=0;
		int count=countDigits(n);
		int temp=n;
		while(n>0)
		{
			last=n%10;
			arm=arm+(int)Math.pow(last, count);
			n=n/10;
		}
		if(arm==temp)
		{
			System.out.println("Armstrong number");
		}
		else
		{
			System.out.println("Not armstrong number");
		}
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		armstrongNumber(n);		
	}
}
//write a program to print Armstrong number 153=1^3+5^3+3^3=1+125+27=153
