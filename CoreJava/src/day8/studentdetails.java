package day8;
import java.util.*;
public class studentdetails {
	String name;
	String rollno;
	int age;
	char gender;
	String department;
	studentdetails(){
		name="sam";
		rollno="111";
		age=1500;
		gender='M';
		department="CSE";
		
	}
	
	studentdetails(String s,String r,int a,char g,String d){
		this.name=s;
		this.rollno=r;
		this.age=a;
		this.gender=g;
		this.department=d;
		
		
	}
	
	 void display(){
		 System.out.println("Name : "+name);
		 System.out.println("Roll No : "+rollno);
		 System.out.println("Age : "+age);
		 System.out.println("Gender : "+gender);
		 System.out.println("Department : "+department);
		 System.out.println();
	 }
	 
	 
}
