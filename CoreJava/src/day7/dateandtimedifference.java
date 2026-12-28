package day7;
import java.time.*;
public class dateandtimedifference {

	public static void main(String[] args) {
		LocalDate t=LocalDate.now();
		LocalDate t1=LocalDate.of(2006, 11,20);
		Period p=Period.between(t, t1);
		System.out.println(p);
		System.out.println(p.getYears()+" "+p.getMonths()+" "+p.getDays());
		
		LocalTime time1=LocalTime.now();
		LocalTime time2=LocalTime.of(10,45);
		Duration d=Duration.between(time2, time1);
		System.out.println(d);
		System.out.println(d.toMinutes());
		System.out.println(d.toSeconds());
		System.out.println(d.toHours());
		System.out.println(d.toMinutesPart());
		System.out.println(d.toSecondsPart());
		System.out.println(d.toHoursPart());
	}

}
