package placement;
import java.util.*;
public class markavgcalc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] marks = new int[5];
		for(int i=0;i<marks.length;i++){
		    int a=sc.nextInt();
		    if(a<=100){
		        marks[i]=a;
		    }
		}
		int total=0;
		float average;
		float percent;
		for(int i=0;i<marks.length;i++){
		    total+=marks[i];
		}
		average=(float)total/5;
		percent=(float)(average/500)*100;
		System.out.println("Total marks : "+total);
		System.out.println("Average marks : "+average);
		System.out.println("Percentage marks : "+percent+"%");
		

	}

}
