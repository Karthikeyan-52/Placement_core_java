package day3;
import java.util.*;
public class sumofdigits {
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t= sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int sum=0;
		    while(n>0){
		        int temp=n%10;
		        sum+=temp;
		        n=n/10;
		    }
		    System.out.println(sum);
		}

	}
}
