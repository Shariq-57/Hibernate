import java.util.Scanner;

public class CyclicallyRotate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int[] cyclicallyRotate = roted(arr);
		for(int i=0; i<arr.length; i++) {
			System.out.println(cyclicallyRotate[i]);
		}
	}
	public static int[] roted(int[] arr) {
		int last = arr[arr.length-1];
		for(int i=arr.length-1; i>0; i--) {
			arr[i] = arr[i-1];
		}
		arr[0] = last;
		return arr;
	}
}
