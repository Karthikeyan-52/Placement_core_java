package placement;

import java.util.*;

public class salarycalc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter basic salary: ");
        double basic = sc.nextDouble();

        double HRA = (basic * 20) / 100;
        double DA = (basic * 10) / 100;

        double gross = basic + HRA + DA;

        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + HRA);
        System.out.println("DA: " + DA);
        System.out.println("Gross Salary: " + gross);

        sc.close();
    }
}