package day4;
import java.util.*;
public class arraysortwithoutsorting {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]&& arr[j]!=-1) {
					arr[j]=-1;
				}
			}
		}
		for(int i=0;i<n;i++) {
			if(arr[i]!=-1) {
				System.out.print(arr[i]+" ");
			}
		}
	}
}
