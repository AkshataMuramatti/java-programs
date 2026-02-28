package pattern;

import java.util.Scanner;

public class hollowSqurePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbr of rows");
		int num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=num;j++) {
				if(i==1 ||i==num || j==1|| j==num) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				System.out.print(" ");
				
			}
			System.out.println();
		}

	}

}
