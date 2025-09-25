package arrayprogram;

import java.util.Scanner;

public class SmallNum {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the size of the array");
		int n=sc.nextInt();
		int[] x=new int [n];
		System.out.println("enter the  " +n+ "");
		for (int i=0; i<n;i++)
		{
			x[i] =sc.nextInt();
			
		}
		int sm=getSmall(x);
		System.out.println("smallest number is" +  sm);
	}

	private static int getSmall(int[] ar) {
		int small =ar[0];
		for (int i=1;i<ar.length;i++)
		{
			if(ar[i]<small)
				small= ar[i];
		}
		return small;
	}
}
	