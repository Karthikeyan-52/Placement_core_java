package day4;
import java.util.*;
public class rotatearray {

	public static void main(String[] args) {
		class Solution {
		    public void rotate(int[] nums, int k) {
		        int len=nums.length;
		        k=k%len;
		        for(int j=0;j<k;j++){
		            int num=nums[len-1];
		            for(int i=len-1;i>0;i--){
		                nums[i]=nums[i-1];
		            }
		            nums[0]=num;
		        }
		        for(int i=0;i<len;i++){
		            System.out.print(nums[i]+" ");
		        }
		    }
		}

	}

}
