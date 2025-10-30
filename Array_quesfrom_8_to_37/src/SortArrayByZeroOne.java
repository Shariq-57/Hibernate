import java.util.Scanner;

public class SortArrayByZeroOne {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter size of the array 1: ");
			int size1 = sc.nextInt();
			
			int[] arr = new int[size1];
			System.out.println("enter elements");
			for(int i=0; i<arr.length; i++) {
				arr[i] = sc.nextInt();
			}   
			
			int[] SortArrayByZeroOne = SortArrayByZeroOne(arr);
			for(int i=0; i<arr.length; i++) {
				System.out.println(SortArrayByZeroOne[i]);
			}
		}
		
		public static int[] SortArrayByZeroOne(int[] arr) {
		    for (int i = 0; i < arr.length; i++) {
		        for (int j = i + 1; j < arr.length; j++) {
		            if (arr[i] > arr[j]) {
		                int temp = arr[i];
		                arr[i] = arr[j];
		                arr[j] = temp;
		            }
		        }
		    }
		    return arr;
		}
}
		

		