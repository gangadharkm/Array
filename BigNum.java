package arrayprogram;

import java.util.Scanner;

public class BigNum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				System.out.println("enter the size of the array");
				int n=sc.nextInt();
				int[] x= new int[n];
				System.out.println("enter the "+n+"");
				for (int i=0;i<n;i++)
				{
					x[i]=sc.nextInt();
				}
				int bg=getBiggest(x);
				System.err.println(bg);
				
	}

	private static int getBiggest(int[] ar) {
		int big = ar[0];
		for (int i=1; i<ar.length;i++)
		{
			if(ar[i]> big)
				big =ar[i];
			
		}
		return big;
	}

}
