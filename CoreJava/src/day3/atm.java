package day3;
import java.util.*;
public class atm {
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int X=sc.nextInt();
		double Y=sc.nextDouble();
		if(X%5==0 && X+0.5<=Y){
		    System.out.printf("%.2f",Y-X-0.50);
		}else{
		    System.out.printf("%.2f",Y);
		}

	}
}
