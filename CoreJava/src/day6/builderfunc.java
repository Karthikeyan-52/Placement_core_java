package day6;
import java.util.*;
public class builderfunc {

	public static void main(String[] args) {
			String st="hello";
			StringBuilder str=new StringBuilder(st);
			System.out.println(str.append("world"));
			System.out.println(str.insert(5, " "));
			str.setCharAt(0, 'H');
			System.out.println(str);
			System.out.println(str.reverse());
			System.out.println(str.replace(0, 4,"HELL"));
			String s1=str.toString();
			
		}

}
