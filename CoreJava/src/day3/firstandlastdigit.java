package day3;
import java.util.*;
public class firstandlastdigit {
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int sum=0;
		    int last=n%10;
		    int first=n;
		    while(first>=10){
		        first=first/10;
		    }
		    sum=last+first;
		    System.out.println(sum);
		}

	}
}
