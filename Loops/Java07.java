package Loops;

import java.util.Scanner;

public class Java07 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				System.out.println(i);
			}
		}		
	}
}
// Print all the factors====factors are number is which divided original number perfectly
//n*i factors have 1 and end number itself.
//i*n multiples which start number itself and end infinity
//1===1
//2===1,2
//4===1,2,4
//6===1,2,3,6
//8===1,2,4,8
//10===1,2,5,10