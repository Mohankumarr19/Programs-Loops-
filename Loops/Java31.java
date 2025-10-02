package Loops;

import java.util.Scanner;

public class Java31 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int n=scanner.nextInt();
		int a=0, b= 1;

		for (int i = 1; i <= n;i++) {
			System.out.print(a+" ");

			// compute the next term
			int c = a+b;
			a = b;
			b = c;
		}

	}

}
//Fibonacci series of a number
