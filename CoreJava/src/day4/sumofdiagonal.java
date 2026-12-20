package day4;

import java.util.Scanner;

public class sumofdiagonal {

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
		int sum=0;
		for(int i=0;i<col;i++) {
				sum+=arr[i][i];
			}
			System.out.println(sum);
			
		}

	}


