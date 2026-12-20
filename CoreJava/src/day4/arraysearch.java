package day4;
import java.util.Scanner;
public class arraysearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int len=sc.nextInt();
		int[] arr=new int[len];
		for(int i=0;i<len;i++) {
			arr[i]=sc.nextInt();
		}
		int target=sc.nextInt();
		String str="not found";
		int n=0;
		for(int i=0;i<len;i++) {
			if(arr[i]==target) {
				str="found";
				n=i;
				break;
			}
		}
		if(str=="found") {
			System.out.println("The target element if found at the index "+n);
		}else {
			System.out.println("Target Not found");
		}
		
		
	}

}
