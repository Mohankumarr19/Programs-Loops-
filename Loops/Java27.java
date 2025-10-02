package Loops;
import java.util.Scanner;
public class Java27 {
	public static int reverseNumber(int n)
	{
		int last=0,rev=0;
		while(n>0)
		{
			last=n%10;  
			 if(n%2!=0)                //To print only even number in reverse order
			 {
		                         //if(n%2!=0) to print only odd number in reverse order
				rev=rev*10+last;
		     }
			
			n=n/10;
		}
		return rev;
		
	}
	
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int res=reverseNumber(n);
		System.out.println(res);
	}

}
//Given integer n.write a program to print n in reverse number