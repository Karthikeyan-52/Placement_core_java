package day5;
import java.util.*;
public class indexoffirstoccurence {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String str1=sc.next();
		boolean value=str.contains(str1);
		if(value) {
			System.out.print(str.indexOf(str1));
		}else {
			System.out.print("-1");
		}

	}

}
