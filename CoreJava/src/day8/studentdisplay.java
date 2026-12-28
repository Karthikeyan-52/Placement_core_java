package day8;
import java.util.*;
public class studentdisplay {
	public static void main(String[] args) {
		studentdetails std=new studentdetails();
		studentdetails std1=new studentdetails();
		studentdetails std2=new studentdetails();
		std.name="karthi";
		std.rollno="24ucs152";
		std.age=20;
		std.gender='M';
		std.department="CSE";
		
		std1.name="karthi";
		std1.rollno="24ucs152";
		std1.age=18;
		std1.gender='M';
		std1.department="CSE";
		
		std2.name="karthi";
		std2.rollno="24ucs152";
		std2.age=30;
		std2.gender='M';
		std2.department="CSE";
		
		std.display();
		std1.display();
		std2.display();
		
		
		//Constructor
		studentdetails std4=new studentdetails();
		std4.display();
		
		studentdetails std5=new studentdetails("ram","123",12,'M',"AIDS");
		std5.display();
	}
	

}
