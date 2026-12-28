package day7;
import java.time.*;
import java.time.format.*;
import java.util.*;
public class datetimeformatter {

	public static void main(String[] args) {
		String s="01-15-2025";
		DateTimeFormatter f=DateTimeFormatter.ofPattern("MM-dd-yyyy");
		LocalDate d=LocalDate.parse(s,f);
		System.out.println(d);
		
		String s1 = "10:35";
		DateTimeFormatter f1 = DateTimeFormatter.ofPattern("HH:mm");
		LocalTime d1 = LocalTime.parse(s1, f1);
		System.out.println(d1);
		
		
		String str="15-01-2006 10:30 PM";
		DateTimeFormatter f2=DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a", Locale.US);
		LocalDateTime st=LocalDateTime.parse(str,f2);
		System.out.println(st);
		
		
		
		LocalDateTime t=LocalDateTime.of(2025, 12,23,22,45,23);
		System.out.println(t.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("MM-dd-yyyy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("E MM.dd.yyyy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEE MM/dd/yyyy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("hh/mm/ss")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("hh:mm:ss")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("hh/mm/ss a")));
				
		
	}

}
