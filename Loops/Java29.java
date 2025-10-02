package Loops;
import java.util.Scanner;
public class Java29 {
	public static int reverseNumber(int n)
	{
		int last=0,rev=0;
		while(n>0)
		{		
				last=n%10;       // check even or odd numberis palidrome first two statement in if block
				rev=rev*10+last; //if(n%2==0) or if(n%2!=0)
				n=n/10;
		}
		return rev;		
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int res=reverseNumber(n);
		if(n==res)
		{
			System.out.println("Palidrome");
		}
		else
		{
			System.out.println("Not palidrome");
		}
	}
}
//Check the given number is palidrome 
