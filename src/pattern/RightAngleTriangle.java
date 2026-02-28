package pattern;

import java.util.Scanner;

public class RightAngleTriangle {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		System.out.println("enter the Number of rows");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++)
			{
				System.out.print(j);
			}
			System.out.println();
		}
		

	}

}
