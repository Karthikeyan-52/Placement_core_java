package day6;
import java.util.regex.*;
import java.util.*;
public class checkalphabet {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		boolean alp=(str.matches("^[a-zA-Z]+$"));
		System.out.println(alp);

	}

}
