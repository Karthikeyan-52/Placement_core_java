package day6;
import java.util.regex.*;
import java.util.*;
public class validateemail {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		boolean email=(str.matches("^[a-z]+[A-Z0-9]+@[a-z]+\\.[a-z]{2,}$"));
		if(email) {
			System.out.println("It is a mail");
		}else {
			System.out.print("Not A email");
		}

	}

}
