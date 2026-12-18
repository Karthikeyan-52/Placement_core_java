package placement;

import java.util.*;

public class simpleintrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        float P = sc.nextFloat();
        System.out.print("Enter rate of interest: ");
        float R = sc.nextFloat();
        System.out.print("Enter time in years: ");
        float N = sc.nextFloat();
        float SI = (P * N * R) / 100;
        System.out.println("Simple Interest: " + SI);
        sc.close();
    }
}
