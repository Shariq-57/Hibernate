import java.util.Scanner;

public class ReverseArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();

		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int[] ReverseArray = ReverseArray(arr);
		for(int i=0; i<size1; i++) {
			System.out.println(ReverseArray[i]);
		}
	}
	
	public static int[] ReverseArray(int[]arr) {
		int [] newArr = new int[arr.length];
		for(int i=0; i<arr.length; i++) {
			newArr[i] = arr[arr.length-1 - i];
		}
	        return newArr;
	}
}
