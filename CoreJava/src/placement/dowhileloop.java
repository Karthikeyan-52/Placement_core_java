package placement;
import java.util.*;
public class dowhileloop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		do {
			System.out.println("Number : "+num);
			break;
		}while(num%2==0);
	}
}
