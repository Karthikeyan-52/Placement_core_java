package day6;
import java.util.regex.*;
import java.util.*;
public class regexcountnum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		int count=0;
		Pattern p=Pattern.compile("[0-9]");
		Matcher m=p.matcher(str);
		while(m.find()) {
			count++;
		}
		System.out.print(count);

	}

}
