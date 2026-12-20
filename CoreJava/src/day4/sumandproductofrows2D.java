package day4;
import java.util.*;
public class sumandproductofrows2D {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int col=sc.nextInt();
		int row=sc.nextInt();
		int[][] arr=new int[col][row];
		for(int i=0;i<col;i++) {
			for(int j=0;j<row;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<col;i++) {
			int sum=0;
			int product=i;
			for(int j=0;j<row;j++) {
				sum+=arr[i][j];
				product*=arr[i][j];
			}
			System.out.println(sum);
			System.out.println(product);
		}

	}

}
