package day5;
import java.util.*;
public class stringinputs {

	public static void main(String[] args) {
		String s1="karthi";
		String l1=new String("karthi");
		String s2="karthi";
		String l2=new String("karthi");
		System.out.println(s1==s1);
		System.out.println(s1==l1);
		System.out.println(l1==l2);
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(l1));
		System.out.println(l2.equals(l1));

	}

}
