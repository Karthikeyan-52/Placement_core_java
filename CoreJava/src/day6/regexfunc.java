package day6;
import java.util.regex.*;
public class regexfunc {

	public static void main(String[] args) {
		Pattern p=Pattern.compile("[0-9 ]+");
		Matcher m=p.matcher("tyuiok1234567ert2345");
		while(m.find()) {
			System.out.println(m.group());
		}
		
		String st="9876543210";
		boolean d=(st.matches("^[6-9]\\d{9}$"));
		System.out.println(d);
		
		
		String email="karthi123@gmail.com";
		boolean e=(email.matches("^[a-z]+[a-z0-9]+@[a-z]+\\.[a-z]{2,}$"));
		System.out.println(e);
		
		String pass="Kart980hi@123";
		boolean pa=(pass.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$"));
		
		System.out.println(pa);

	}

}
