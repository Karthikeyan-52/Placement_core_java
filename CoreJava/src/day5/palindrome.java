package day5;
import java.util.*;
public class palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char[] ch=str.toCharArray();
		String str1="";
		for(int i=str.length()-1;i>=0;i--) {
			str1+=ch[i];
		}
		if(str.equals(str1)) {
			System.out.println("Palindrone");
		}
		else {
			System.out.println("Not Palindrone");
	}
	}

}
