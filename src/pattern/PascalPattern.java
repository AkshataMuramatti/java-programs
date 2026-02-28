package pattern;

import java.util.Scanner;

public class PascalPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of rows");
		int num=sc.nextInt();
		for(int i=1;i<=num;i++) {
			int number=1;
			for(int j=num-i;j>=1;j--) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(number+" ");
				number=number*(i-j)/j;
			}
			System.out.println();
		}

	}

}
