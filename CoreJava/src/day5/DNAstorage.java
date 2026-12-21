package day5;
import java.util.*;
public class DNAstorage {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String ans="";
		for(int i=0;i<str.length();i+=2) {
			
				String st=str.substring(i,i+2);
				if(st.equals("00")) {
					ans+="A";
				}else if(st.equals("01")) {
					ans+="T";
				}else if(st.equals("10")) {
					ans+="C";
				}else {
					ans+="G";
				}
			
			
		}
		System.out.print(ans);
	}
}
