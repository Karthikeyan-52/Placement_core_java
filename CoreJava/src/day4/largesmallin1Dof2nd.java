package day4;
import java.util.*;
public class largesmallin1Dof2nd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int large=Integer.MIN_VALUE;
		int small=Integer.MAX_VALUE;
		int large2=Integer.MIN_VALUE;
		int small2=Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			if(arr[i]>large) {
				large2=large;
				large=arr[i];
			}
			else if(arr[i] > large2 && arr[i] != large) {
                large2 = arr[i];
            }
			if(arr[i]<small) {
				small2=small;
				small=arr[i];
			}
			else if(arr[i] < small2 && arr[i] != small) {
                small2 = arr[i];
            }
		}
		System.out.println(large2);
		System.out.println(small2);

	}

}
