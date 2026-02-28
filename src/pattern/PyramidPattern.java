package pattern;

import java.util.Scanner;

public class PyramidPattern {
	public static void PrintPyramid(int n) {
		
		for(int i=1;i<=n;i++)
		{
			for(int j=n-i;j>=1;j--) {
				System.out.print(" ");
			}
			 for (int j=0; j<i; j++ )
	            {
	                // printing stars
	                System.out.print("* ");
	            }
	 
			System.out.println();
		}

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of rows");
		int num=sc.nextInt();
		PrintPyramid(num);
		}
}
