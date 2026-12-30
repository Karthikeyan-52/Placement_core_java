package day10;

public class car extends vehicleinherit{
	String model="Audi";
	car(){
		super();
		System.out.println("car construct");
	}
	void display() {
		super.display();
		System.out.println(model);
	}
	void speed() {
		System.out.println("speed func");
	}
}
