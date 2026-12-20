package day3;
import java.util.*;
public class sumit {
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int a=sc.nextInt();
		    int b=sc.nextInt();
		    int c=sc.nextInt();
		    if(a+b==c){
		        System.out.println("Yes");
		    }else{
		        System.out.println("No");
		    }
		}

	}
}
