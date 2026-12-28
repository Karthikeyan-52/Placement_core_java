package day7;
import java.time.*;
public class datefunc {
	public static void main(String[] args) {
		LocalDate t1=LocalDate.of(2016,12,23);
		LocalDate t2=LocalDate.of(2026,12,23);
		t1.getDayOfMonth();
		t1.getMonth();
		t1.getYear();
		t1.isEqual(t2);
		t1.plusDays(5);
		t1.isBefore(t2);
		t1.isAfter(t2);
	}
}
