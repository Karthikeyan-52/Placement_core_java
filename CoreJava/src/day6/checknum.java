package day6;
import java.util.Scanner;
import java.util.regex.*;
public class checknum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		boolean num=(str.matches("^[0-9]+$"));
		System.out.println(num);

	}

}
