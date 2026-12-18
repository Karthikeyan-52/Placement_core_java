package placement;
import java.util.*;
public class reversedigit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1=sc.nextInt();
		int num=num1;
		int rev=0;
		while(num>0) {
			int temp=num%10;
			rev=(rev*10)+temp;
			num/=10;
		}
		if(num1==rev) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}

	}

}
