package day5;
import java.util.*;
public class pangram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		boolean value=true;
		for(char i='a';i<='z';i++) {
			if(str.indexOf(i)==-1) {
				value=false;
				break;
			}
		}
		if(value) {
			System.out.println("Pangram");
		}else {
			System.out.println("Not Pangram");
		}
	}

}
