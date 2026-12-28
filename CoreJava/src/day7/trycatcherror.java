package day7;
import java.time.*;
import java.time.format.*;
import java.util.*;
public class trycatcherror {

	public static void main(String[] args) {
		String s="01-15-2025";
		DateTimeFormatter f=DateTimeFormatter.ofPattern("MM-dd-yyyy");
		try {
			LocalDate d=LocalDate.parse(s,f);
			System.out.println(d);
		}catch(DateTimeParseException e) {
			System.out.print("Invalid");
		}
		
		

	}

}
