package placement;
import java.util.*;
public class sumandproductofdigit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num = sc.nextInt();
		int sum=0;
		int product=1;
		int temp=num;
		while(temp>0) {
			int rem=temp%10;
			sum+=rem;
			product*=rem;
			temp/=10;
		}
		System.out.println(sum);	
		System.out.println(product);
	}

}
