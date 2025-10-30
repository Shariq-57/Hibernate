import java.util.Scanner;

public class SubArraySumZero {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		boolean SubArraySumZero = SubArraySumZero(arr);
		if(SubArraySumZero) System.out.println("Yes");	 
		else System.out.println("No");
	}
	public static boolean SubArraySumZero(int[] arr) {
	    for(int i=0; i<arr.length; i++) {
			int sum = 0;
	    	for(int j=i; j<arr.length; j++) {
	    		sum += arr[j];
	    		if(sum == 0) {
	    			return true;
	    		} 
	    	}
	    }
	    return false;
	}
}
