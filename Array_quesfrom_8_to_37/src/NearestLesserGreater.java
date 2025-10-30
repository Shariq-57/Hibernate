import java.util.Scanner;

public class NearestLesserGreater {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		System.out.println("enter num: ");
		int num = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		NearestLesserGreater(arr, num);
	}
	
	public static void NearestLesserGreater(int[]arr, int num) {
		  Integer lesser = null, greater = null;

	        for (int val : arr) {
	            if (val < num) {
	                if (lesser == null || val > lesser) {
	                    lesser = val; // nearest smaller
	                }
	            }
	            if (val > num) {
	                if (greater == null || val < greater) {
	                    greater = val; // nearest greater
	                }
	            }
	        }
	        
	        if (lesser != null)
	            System.out.println("Element lesser than " + num + " is : " + lesser);
	        else
	            System.out.println("No lesser element found");

	        if (greater != null)
	            System.out.println("Element greater than " + num + " is : " + greater);
	        else
	            System.out.println("No greater element found");
	}
}
