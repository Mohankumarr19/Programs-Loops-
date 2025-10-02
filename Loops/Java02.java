package Loops;

import java.util.Scanner;

public class Java02 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for(int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
			System.out.print(i +" ");
		    }
		
	    }

    }
}
//printing even number using for inside if
//i%3==0  ||  i%2!=0  printing odd numbers