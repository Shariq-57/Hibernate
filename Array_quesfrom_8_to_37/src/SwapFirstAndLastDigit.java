import java.util.Scanner;

public class SwapFirstAndLastDigit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();

		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int[] SwapFirstAndLastDigit = SwapFirstAndLastDigit(arr);
		for(int i=0; i<size1; i++) {
			System.out.println(SwapFirstAndLastDigit[i]);
		}
	}
	
	public static int[] SwapFirstAndLastDigit(int[]arr) {
	          int temp = arr[0];
	          arr[0] = arr[arr.length-1];
	          arr[arr.length-1] = temp;
	        return arr;
	}
}
