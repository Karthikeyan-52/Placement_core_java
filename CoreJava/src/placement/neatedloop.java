package placement;
import java.util.*;
public class neatedloop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int a=2;
		int i=1;
		int count=0;
		while(i<=num) {
			for(int j=1;j<=a;j++) {
				if(a%j==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println(a);
				i++;
			}
			a++;	
		}
	}

}
