package placement;
import java.util.*;
public class arraysum {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 int n=sc.nextInt();
		 int[] arr=new int[n];
		 int oddsum=0;
		 int evensum=0;
		 for(int i=0;i<n;i++) {
			 arr[i]=sc.nextInt();
		 }
		 for(int i=0;i<n;i++) {
			 if(arr[i]%2==0) {
				 evensum+=arr[i];
			 }else {
				 oddsum+=arr[i];
			 }
		 }
		 System.out.println(oddsum);
		 System.out.println(evensum);
	}

}
