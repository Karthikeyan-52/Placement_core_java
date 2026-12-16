package placement;
import java.util.*;
public class identify {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		int asci=(int)ch;
		if(asci==32) {
			System.out.println("Blank space");
		}else if(asci>=48 && asci<=57) {
			System.out.println("Number");
		}else if(asci>=65 && asci<=90 || asci>=97 && asci<=122) {
			System.out.println("Alphabet");
		}else {
			System.out.println("Special Character");
		}
	}
}
