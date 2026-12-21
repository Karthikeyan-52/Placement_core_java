package day5;
import java.util.*;
public class wordle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String str1=sc.next();
		str=str.toUpperCase();
		str1=str1.toUpperCase();
		char[] arr1=str.toCharArray();
		char[] arr2=str1.toCharArray();
		String ans="";
		if(str.length()==str1.length()) {
			for(int i=0;i<str.length();i++) {
				if(arr1[i]==arr2[i]) {
					ans+="G";
				}else {
					ans+="B";
				}
			}
		}
		System.out.print(ans);

	}

}
