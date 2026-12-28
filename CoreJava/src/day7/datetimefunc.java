package day7;
import java.time.*;
import java.time.format.*;
public class datetimefunc {
	public static void main(String[] args) {
		LocalDateTime t=LocalDateTime.now();
		System.out.println(t);
		System.out.println(t.toLocalDate());
		System.out.println(t.toLocalTime());
		LocalDateTime t1=LocalDateTime.of(2025, 12,23,10,30,25);
		System.out.println(t1);
		System.out.println(t.isBefore(t1));
		System.out.println(t.isAfter(t1));
		
		System.out.println(t1.format(DateTimeFormatter.ofPattern("EEEEE dd-MM-yyyy")));
		System.out.println(t1.format(DateTimeFormatter.ofPattern("E dd-MM-yyyy")));
		System.out.println(t1.format(DateTimeFormatter.ofPattern("hh:mm:ss")));
		System.out.println(t1.format(DateTimeFormatter.ofPattern("hh:mm a")));
		
		//It uses all the functions from the date and time
		// DD - date
		// MM - month
		// MMM - month in short form
		// MMMM - month in full form
		// YYYY - year
		// HH - 24hours
		// hh - 12hours
		// mm - minutes
		// ss - seconds
		// a - AM or PM
		
	}
}
