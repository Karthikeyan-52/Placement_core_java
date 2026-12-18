package placement;
import java.util.*;
public class studdetails {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Student Name : ");
		String name = sc.nextLine();
		System.out.println("Enter the roll number : ");
		String rollno = sc.next();
		System.out.println("Enter Age : ");
		int age = sc.nextInt();
		System.out.println("Enter the gender : ");
		char gender = sc.next().charAt(0);
		System.out.println("Enter the percentage : ");
		float percent = sc.nextFloat();
		System.out.println("Enter the Gerade : ");
		char grade = sc.next().charAt(0);
		System.out.println("Name : "+name);
		System.out.println("Roll No : "+rollno);
		System.out.println("Age : "+age);
		System.out.println("Gender : "+gender);
		System.out.println("Percentage : "+percent);
		System.out.println("Grade : "+grade);

	}

}
