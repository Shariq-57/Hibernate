import java.util.Arrays;
import java.util.Scanner;

public class MaxSumIndexElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int MaxSumIndexElement = MaxSumIndexElement(arr);
		   System.out.println(MaxSumIndexElement);
	}
	public static int MaxSumIndexElement(int[] arr) {
		int n=arr.length;
		int maxSum = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++) {
			int curSum = 0;
			for(int j=0; j<arr.length; j++) {
				curSum += j*arr[(j+i)%n];
			}
			if(curSum > maxSum) maxSum = curSum;
	    }
	    return maxSum;
	}
}
