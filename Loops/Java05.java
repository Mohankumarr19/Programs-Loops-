package Loops;

import java.util.Scanner;

public class Java05 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int a=scan.nextInt();
		int b=scan.nextInt();
		for(int i=1;i<=20;i++)
		{
			if(i%a==0  && i%b==0 )
			{
				System.out.print(i +" ");
			}		
		}	
	}
}
//n=20,a=2,b=3 program is multiple of 2 and 3
//To print common multiple of 2 and 3 use ( && ) operator