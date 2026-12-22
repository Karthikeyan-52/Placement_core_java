package day6;
import java.util.regex.*;
import java.util.*;
public class validatemobileno {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		boolean num=(str.matches("^[6-9]\\d{9}$"));
		if(num) {
			System.out.println("It is a Mobile Number");
		}else {
			System.out.println("Not a Mobile Number");
		}

	}

}
