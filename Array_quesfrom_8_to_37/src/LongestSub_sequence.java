import java.util.Arrays;
import java.util.Scanner;

public class LongestSub_sequence {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int LongestSub_sequence = LongestSub_sequence(arr);
		   System.out.println(LongestSub_sequence);
	}
	public static int LongestSub_sequence(int[] arr) {
		Arrays.sort(arr);
		int count = 1;
	    for(int i=0; i<arr.length-1; i++) {
			if(arr[i] + 1 == arr[i+1]) {
				count++;
			} else return count;
	    }
	    return count;
	}
}
