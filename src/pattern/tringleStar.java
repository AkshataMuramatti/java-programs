package pattern;
import java.util.Scanner;

public class tringleStar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 Scanner sc=new Scanner(System.in);
	 int n=sc.nextInt();
	 StarTringle(n);
	 }
	public static void StarTringle(int k)
	{
		for(int i=1;i<=k;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();			
		}
	}

}
