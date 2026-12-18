package placement;
import java.util.*;
import java.lang.*;
public class amstrongnum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int n=num;
		int n1=num;
		int count=0;
		int num1=0;
		while(n>0) {
			int temp=n%10;
			count++;
			n/=10;
		}
		while(n1>0) {
			int temp=n1%10;
			num1=num1+(int)Math.pow(temp, count);
			n1/=10;
		}
		if(num==num1) {
			System.out.println("Amstrong number");
		}else {
			System.out.println("Not Amstrong number");
		}
		int[] arr= new int[] {1,2};

	}

}
