package day4;
import java.util.*;
public class sumandproductofmatrix {

	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int col=sc.nextInt();
			int row=sc.nextInt();
			int[][] arr1=new int[col][row];
			int[][] arr2=new int[col][row];
			for(int i=0;i<col;i++) {
				for(int j=0;j<row;j++) {
					arr1[i][j]=sc.nextInt();
				}
			}
			for(int i=0;i<col;i++) {
				for(int j=0;j<row;j++) {
					arr2[i][j]=sc.nextInt();
				}
			}
			int[][] sum=new int[col][row];
			int[][] product=new int[col][row];
			for(int i=0;i<col;i++) {
				for(int j=0;j<row;j++) {
					sum[i][j]=arr1[i][j]+arr2[i][j];
					product[i][j]=arr1[i][j]*arr2[i][j];
				}
			}
			System.out.println("Sum:");
	        for (int i=0;i<col;i++) {
	            for (int j=0;j<row;j++) {
	                System.out.print(sum[i][j] + " ");
	            }
	            System.out.println();
	        }
	        System.out.println("Product:");
	        for (int i=0;i<col;i++) {
	            for (int j=0;j<row;j++) {
	                System.out.print(product[i][j] + " ");
	            }
	            System.out.println();
	        }
			

	}

}
