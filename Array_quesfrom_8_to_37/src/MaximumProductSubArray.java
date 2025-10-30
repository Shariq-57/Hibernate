import java.util.Scanner;

public class MaximumProductSubArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int MaximumProductSubArray = MaximumProductSubArray(arr);
		   System.out.println(MaximumProductSubArray);
	}
	public static int MaximumProductSubArray(int[] arr) {
		int mex = Integer.MIN_VALUE;
	    for(int i=0; i<arr.length; i++) {
			int product = 1;
	    	for(int j=i; j<arr.length; j++) {
	    		product *= arr[j];
	    	    if(mex < product) {
	    		    mex = product;
	    	    }
	    	}
	    }
	    return mex;
	}
}
