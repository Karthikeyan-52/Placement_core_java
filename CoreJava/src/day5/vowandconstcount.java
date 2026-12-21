package day5;
import java.util.*;
public class vowandconstcount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int vow=0;
		int con=0;
		char[] ch=str.toCharArray();
		for(char i:ch) {
			if(i=='a' || i=='e' || i=='o' || i=='u' || i=='i') {
				vow++;
			}
			else {
				con++;
			}
		}
		String str1="";
		for(int i=str.length()-1;i>=0;i--) {
			str1+=ch[i];
		}
		System.out.println(vow);
		System.out.println(con);
		System.out.println(str1);

	}

}
