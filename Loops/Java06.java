package Loops;

import java.util.Scanner;

public class Java06 {

	public static void main(String[] args) {
			Scanner scan=new Scanner(System.in);
			int n=scan.nextInt();
			for(int i=1;i<=10;i++)
			{
				System.out.println(n +" x "+i+ " = "+n*i);
			}
	}

}
// To print the multiplication table of n till 10       input=5
//output 5 x 1 = 5........5 x 10 = 50