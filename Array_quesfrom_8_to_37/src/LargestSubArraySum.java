import java.util.Scanner;

public class LargestSubArraySum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int LargestSubArraySum = LargestSubArraySum(arr);
		   System.out.println(LargestSubArraySum);
	}
	public static int LargestSubArraySum(int[] arr) {
		int mex = Integer.MIN_VALUE;
	    for(int i=0; i<arr.length; i++) {
			int sum = 0;
	    	for(int j=i; j<arr.length; j++) {
	    		sum += arr[j];
	    	    if(mex < sum) {
	    		    mex = sum;
	    	    }
	    	}
	    }
	    return mex;
	}
}
