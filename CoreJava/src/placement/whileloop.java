package placement;
import java.util.*;
public class whileloop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int a=0,b=1;
		int i=0;
		while(i<num) {
			System.out.print(a+" ");
			int c=a+b;
			a=b;
			b=c;
			i++;
		}
		
		
		}
}
