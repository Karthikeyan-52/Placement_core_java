package day3;
import java.util.Scanner;
public class largestandsecondlargest {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int count =0;
            int temp=0;
            for(int i=0;i<a.length-1;i++){
                for(int j=i+1;j<a.length;j++){
                    if(a[i]!=a[j]){
                        temp=a[i]+a[j];
                        if(temp>count){
                            count=temp;
                        }
                    }
                    
                }
            }
            System.out.println(count);
            
        }
    }
}
