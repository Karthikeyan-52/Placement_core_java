package day7;
import java.time.*;
public class timefunc {

	public static void main(String[] args) {
		LocalTime t=LocalTime.now(ZoneId.of("Asia/Kolkata"));
		LocalTime t1=LocalTime.of(10,45);
		System.out.println(t1.getHour());
		System.out.println(t1.getMinute());
		System.out.println(t1.getSecond());
		System.out.println(t1.plusMinutes(10));
		System.out.println(t1.plusSeconds(35));
		System.out.println(t1.isAfter(t));
		System.out.println(t1.isBefore(t));
		System.out.print(t);
		
		

	}

}
