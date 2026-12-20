package day4;
import java.util.*;
public class largestandsmallestin1Darray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int large=arr[n-1];
		int small=arr[0];
		for(int i=0;i<n;i++) {
			if(arr[i]>large) {
				large=arr[i];
			}else if(arr[i]<small) {
				small=arr[i];
			}
		}
		System.out.println(large);
		System.out.println(small);

	}

}
