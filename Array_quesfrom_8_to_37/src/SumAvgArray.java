import java.util.Scanner;

public class SumAvgArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();

		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		SumAvgArray(arr);
	}
	
	public static void SumAvgArray(int[]arr) {
       int sum = 0, avg = 0;
	        for (int val : arr) {
	          sum += val;
	        }
	        avg = sum/arr.length;
	        
	        System.out.println("sum : "+sum);
	        System.out.println("avg : "+avg);
	}
}
