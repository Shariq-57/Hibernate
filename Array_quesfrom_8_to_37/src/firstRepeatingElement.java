import java.util.Scanner;

public class firstRepeatingElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int firstRepeatingElement = firstRepeatingElement(arr);
			System.out.println(firstRepeatingElement);
		
	}
	public static int firstRepeatingElement(int[] arr) {
		int result=0;
        for(int i=0; i<arr.length-1; i++) {
        	for(int j=i+1; j<arr.length; j++) {
        		if(arr[i] == arr[j]) {
        			return result = arr[i];
        		}
        	}
        }
		return result;
	}
}
