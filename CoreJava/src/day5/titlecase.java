package day5;
import java.util.*;
public class titlecase {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char[] arr=str.toCharArray();
		for(int i=0;i<str.length();i++) {
			
			if(i==0) {
				char ch=arr[i];
				arr[i]=Character.toUpperCase(ch);
			}
			if(arr[i]==' ' && i+1<str.length()) {
				char ch=arr[i+1];
				arr[i+1]=Character.toUpperCase(ch);
			}
		}
		String str1=new String(arr);
		System.out.print(str1);
	}
}